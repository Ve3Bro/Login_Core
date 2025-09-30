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
            <h1>Bienvenid@ de vuelta a la aplicación de Login y Registro, ${sessionScope.usuarioLogueado.nombre}!</h1>
            <button href="/logout">Cerrar sesión</button>
        </c:if>
    </body>
</html>
