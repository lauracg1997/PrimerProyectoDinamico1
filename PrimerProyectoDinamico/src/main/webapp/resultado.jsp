<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Resultado billetes y monedas</title>
</head>
<body>
<h1>Resultado del desglose</h1>

<%
    Integer cantidad = (Integer) request.getAttribute("cantidad");
    ArrayList<String> desglose = (ArrayList<String>) request.getAttribute("desglose");
%>

<p>Cantidad introducida: <strong><%= cantidad %> €</strong></p>

<ul>
<%
    if (desglose != null) {
        for (String linea : desglose) {
%>
    <li><%= linea %></li>
<%
        }
    }
%>
</ul>

<p>
    <a href="index.html">Volver</a>
</p>

</body>
</html>
