<%-- 
    Document   : login
    Created on : 4 ene. 2026, 14:40:11
    Author     : LENOVO
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - My Construction</title>
</head>
<body>
    <h2>Iniciar sesión</h2>

    <form action="login" method="post">
        <label>Usuario:</label>
        <input type="text" name="username" required />
        <br/><br/>

        <label>Contraseña:</label>
        <input type="password" name="password" required />
        <br/><br/>

        <button type="submit">Ingresar</button>
    </form>

    <p style="color:red;">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
    </p>
</body>
</html>
