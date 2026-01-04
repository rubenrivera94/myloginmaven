<%-- 
    Document   : home
    Created on : 4 ene. 2026, 14:45:51
    Author     : LENOVO
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String user = (String) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Inicio - My Construction</title>
</head>
<body>
    <h2>Bienvenido, <%= user %></h2>
    <p>Acceso autorizado al sistema.</p>

    <form action="logout" method="post">
        <button type="submit">Cerrar sesión</button>
    </form>
</body>
</html>
