<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Inicio</title>
        <link rel="stylesheet" href="/css/styles.css">
    </head>
    <body>
        <c:if test="${not empty sessionScope.usuarioLogueado}">
            <h1>Bienvenido, ${sessionScope.usuarioLogueado.nombre}!</h1>
            <p>Has iniciado sesión correctamente.</p>
            <a href="/logout">Cerrar sesión</a>
        </c:if>

        <c:if test="${empty sessionScope.usuarioLogueado}">
            <p>No estás logueado. <a href="/">Iniciar sesión</a></p>
        </c:if>
    </body>
</html>
