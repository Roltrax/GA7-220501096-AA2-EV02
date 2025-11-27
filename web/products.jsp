<%-- 
    Document   : products
    Created on : 25/11/2025, 9:47:59 a. m.
    Author     : DEWIN
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="co.sena.project.model.Product" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Productos</title>
</head>
<body>
<h2>Lista de Productos</h2>

<%
    List<Product> products = (List<Product>) application.getAttribute("products");
    if (products == null) {
        out.println("<p>No hay productos registrados.</p>");
    } else {
%>
    <table border="1" cellpadding="6" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th><th>Nombre</th><th>Precio</th><th>Stock</th><th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <% for(Product p : products) { %>
            <tr>
                <td><%= p.getId() %></td>
                <td><%= p.getName() %></td>
                <td><%= p.getPrice() %></td>
                <td><%= p.getStock() %></td>
                <td>
                    <!-- Eliminación mediante GET (simple para la evidencia) -->
                    <a href="product?action=delete&id=<%= p.getId() %>">Eliminar</a>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
<% } %>

<p><a href="form.jsp">Agregar nuevo</a> | <a href="index.jsp">Inicio</a></p>
</body>
</html>

