<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%> 
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Usuarios</title>
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 60%; border-collapse: collapse; }
            th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
            th { background-color: #f2f2f2; }
        </style>
    </head>
    <body>
        <h1>Lista de Usuarios Registrados</h1>
        
        <%
            // 1. Obtenemos la lista que el Servlet nos envió en el "request"
            List<String> usuarios = (List<String>) request.getAttribute("listaDeUsuariosDelServlet");
            
            // 2. Verificamos si la lista no está vacía
            if (usuarios != null && !usuarios.isEmpty()) {
        %>
                <table>
                    <tr>
                        <th>Información del Usuario</th>
                    </tr>
                    <%
                        // 3. Usamos un bucle para recorrer cada item de la lista
                        for (String info : usuarios) {
                    %>
                            <tr>
                                <td><%= info %></td>
                            </tr>
                    <%
                        } // Fin del bucle
                    %>
                </table>
        <%
            } else {
                // 4. Si la lista está vacía, mostramos un mensaje
        %>
                <p>No hay usuarios registrados.</p>
        <%
            } // Fin del if
        %>
        <br>
        <a href="index.html">Volver al registro</a>
        
    </body>
</html>