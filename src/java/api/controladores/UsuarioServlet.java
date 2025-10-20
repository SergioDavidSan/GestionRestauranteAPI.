package api.controladores;

// --- 1. IMPORTACIONES NECESARIAS ---
// Estas son las clases que necesitamos para que todo funcione
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author SERGIO
 */
@WebServlet(name = "UsuarioServlet", urlPatterns = {"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {

    /**
     * Handles the HTTP <code>GET</code> method.
     * Este método se usa para PEDIR datos (ej: mostrar la lista de usuarios).
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM usuarios";

        // Creamos una lista para guardar los resultados
        List<String> listaUsuarios = new ArrayList<>();

        try {
            // 3. CONECTAR Y EJECUTAR LA CONSULTA SELECT
            con = ConexionDB.getConnection();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            // 4. RECORRER LOS RESULTADOS Y GUARDARLOS EN LA LISTA
            while (rs.next()) {
                String infoUsuario = "ID: " + rs.getInt("id")
                        + ", Nombre: " + rs.getString("nombre_usuario")
                        + ", Rol: " + rs.getString("rol");
                listaUsuarios.add(infoUsuario);
            }

            // 5. ENVIAR LA LISTA A LA PÁGINA JSP
            request.setAttribute("listaDeUsuariosDelServlet", listaUsuarios);

            // 6. REDIRIGIR AL USUARIO AL JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("verUsuarios.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException e) {
            // Manejo de errores
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Error de SQL al consultar usuarios: " + e.getMessage() + "</h1>");
            }
        } finally {
            // 7. CERRAR RECURSOS
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     * Este método se usa para ENVIAR datos (ej: crear un nuevo usuario).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. OBTENER LOS DATOS DEL FORMULARIO HTML
        String nombreUsuario = request.getParameter("nombre_usuario");
        String contrasena = request.getParameter("contrasena");
        String rol = request.getParameter("rol");

        // 2. PREPARAR LA CONEXIÓN Y LA CONSULTA SQL
        Connection con = null;
        PreparedStatement pstmt = null;
        // ¡OJO! Asegúrate de que el nombre de la columna sea correcto (con o sin ñ)
        String sql = "INSERT INTO usuarios (nombre_usuario, contraseña, rol) VALUES (?, ?, ?)"; 

        try {
            // 3. ESTABLECER LA CONEXIÓN
            con = ConexionDB.getConnection();

            // 4. PREPARAR Y EJECUTAR LA SENTENCIA SQL
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, nombreUsuario);
            pstmt.setString(2, contrasena);
            pstmt.setString(3, rol);

            int filasAfectadas = pstmt.executeUpdate();

            // 5. RESPONDER AL NAVEGADOR
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                if (filasAfectadas > 0) {
                    out.println("<h1>¡Usuario registrado con éxito!</h1>");
                    out.println("<a href='index.html'>Volver al registro</a>");
                } else {
                    out.println("<h1>Error al registrar el usuario.</h1>");
                    out.println("<a href='index.html'>Intentar de nuevo</a>");
                }
            }

        } catch (SQLException e) {
            // Manejo de errores
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Error de SQL: " + e.getMessage() + "</h1>");
                out.println("<a href='index.html'>Intentar de nuevo</a>");
            }
        } finally {
            // 6. CERRAR RECURSOS
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }

    /**
     * Returns a short description of the servlet.
     */
    @Override
    public String getServletInfo() {
        return "Servlet para gestionar usuarios";
    }// </editor-fold>

}