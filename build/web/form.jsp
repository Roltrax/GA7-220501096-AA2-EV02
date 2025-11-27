<%-- 
    Document   : form
    Created on : 25/11/2025, 9:47:21 a. m.
    Author     : JORGE
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Agregar Producto</title>
</head>
<body>
<h2>Agregar Producto</h2>

<% String error = (String) request.getAttribute("error"); %>
<% if (error != null) { %>
    <p style="color:red;"><%= error %></p>
<% } %>

<form action="<%=request.getContextPath()%>/product" method="post">
    <label>Nombre:</label><br>
    <input type="text" name="name" required><br><br>

    <label>Precio:</label><br>
    <input type="text" name="price"><br><br>

    <label>Stock:</label><br>
    <input type="text" name="stock"><br><br>

    <button type="submit">Agregar</button>
</form>

<p><a href="products.jsp">Volver al listado</a></p>
</body>
</html>
