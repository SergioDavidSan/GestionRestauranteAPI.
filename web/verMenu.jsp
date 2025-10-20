<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%> 
<%@page import="java.util.Map"%> <!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Menú del Restaurante</title>
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 80%; border-collapse: collapse; }
            th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
            th { background-color: #f2f2f2; }
            tr:nth-child(even) { background-color: #f9f9f9; }
        </style>
    </head>
    <body>
        <h1>Menú del Restaurante</h1>
        
        <%
            // 1. Obtenemos la lista que el "MenuServlet" nos envió
            List<Map<String, Object>> menu = (List<Map<String, Object>>) request.getAttribute("listaDeMenu");
            
            if (menu != null && !menu.isEmpty()) {
        %>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Plato</th>
                        <th>Descripción</th>
                        <th>Precio</th>
                    </tr>
                    <%
                        // 2. Recorremos la lista y mostramos cada plato en una fila
                        for (Map<String, Object> plato : menu) {
                    %>
                            <tr>
                                <td><%= plato.get("id") %></td>
                                <td><%= plato.get("nombre") %></td>
                                <td><%= plato.get("descripcion") %></td>
                                <td>$<%= plato.get("precio") %></td>
                            </tr>
                    <%
                        } // Fin del bucle
                    %>
                </table>
        <%
            } else {
        %>
                <p>No hay platos registrados en el menú.</p>
        <%
            } // Fin del if
        %>
        
        <br>
        <a href="menu.html">Registrar un nuevo plato</a>
        
    </body>
</html>