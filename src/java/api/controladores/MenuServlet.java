package api.controladores;

// --- 1. IMPORTACIONES NECESARIAS ---
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal; // Para el precio
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap; // Para guardar los datos del plato
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "MenuServlet", urlPatterns = {"/MenuServlet"})
public class MenuServlet extends HttpServlet {

    /**
     * MÉTODO GET: Se usa para PEDIR (ver) la lista de platos.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM menu";

        // Usamos una Lista de Mapas para guardar los platos
        List<Map<String, Object>> listaMenu = new ArrayList<>();

        try {
            con = ConexionDB.getConnection();
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Map<String, Object> plato = new HashMap<>();
                plato.put("id", rs.getInt("id_plato"));
                plato.put("nombre", rs.getString("nombre_plato"));
                plato.put("descripcion", rs.getString("descripcion"));
                plato.put("precio", rs.getBigDecimal("precio"));
                listaMenu.add(plato);
            }

            // Enviamos la lista al JSP
            request.setAttribute("listaDeMenu", listaMenu);

            // Redirigimos al JSP para que muestre la tabla
            RequestDispatcher dispatcher = request.getRequestDispatcher("verMenu.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException e) {
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Error de SQL al consultar el menú: " + e.getMessage() + "</h1>");
            }
        } finally {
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
     * MÉTODO POST: Se usa para ENVIAR (crear) un nuevo plato.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. OBTENER DATOS DEL FORMULARIO HTML
        String nombrePlato = request.getParameter("nombre_plato");
        String descripcion = request.getParameter("descripcion");
        // Convertimos el precio de texto a un número (BigDecimal)
        BigDecimal precio = new BigDecimal(request.getParameter("precio"));

        // 2. PREPARAR CONEXIÓN Y SQL
        Connection con = null;
        PreparedStatement pstmt = null;
        String sql = "INSERT INTO menu (nombre_plato, descripcion, precio) VALUES (?, ?, ?)";

        try {
            con = ConexionDB.getConnection();

            // 3. EJECUTAR EL INSERT
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, nombrePlato);
            pstmt.setString(2, descripcion);
            pstmt.setBigDecimal(3, precio);

            int filasAfectadas = pstmt.executeUpdate();

            // 4. RESPONDER AL NAVEGADOR
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                if (filasAfectadas > 0) {
                    out.println("<h1>¡Plato registrado con éxito!</h1>");
                    out.println("<a href='menu.html'>Registrar otro plato</a>");
                    out.println("<br>");
                    out.println("<a href='verMenu.jsp'>Ver todo el menú</a>");
                } else {
                    out.println("<h1>Error al registrar el plato.</h1>");
                    out.println("<a href='menu.html'>Intentar de nuevo</a>");
                }
            }

        } catch (SQLException e) {
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<h1>Error de SQL: " + e.getMessage() + "</h1>");
            }
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }
}