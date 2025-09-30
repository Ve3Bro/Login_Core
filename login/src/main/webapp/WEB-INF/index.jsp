<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>  
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro/Login</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
<div class="formulario">
    <h1>Registro</h1>
    <form:form method="POST" action="/procesa/registro" modelAttribute="nuevoUsuario">
        <table>
            <tr>
                <td><form:label path="nombreUsuario">Nombre de usuario:</form:label></td>
                <td><form:input path="nombreUsuario" /></td>
                <td><form:errors path="nombreUsuario" cssClass="error" /></td>
            </tr>
            <tr>
                <td><form:label path="correo">Correo electronico:</form:label></td>
                <td><form:input path="correo"/></td>
                <td><form:errors path="correo" cssClass="error" /></td>
            </tr>
            <tr>
                <td><form:label path="contrasenia">Contraseña:</form:label></td>
                <td><form:password path="contrasenia" /></td>
                <td><form:errors path="contrasenia" cssClass="error" /></td>
            </tr>
            <tr>
                <td><form:label path="confirmacionContrasenia">Confirmar contraseña:</form:label></td>
                <td><form:password path="confirmacionContrasenia"/></td>
                <td><form:errors path="confirmacionContrasenia" cssClass="error"/></td>
            </tr>
            <tr>
                <td><form:label path="nombre">Nombre:</form:label></td>
                <td><form:input path="nombre" /></td>
                <td><form:errors path="nombre" cssClass="error" /></td>
            </tr>
            <tr>
                <td><form:label path="apellido">Apellido:</form:label></td>
                <td><form:input path="apellido" /></td>
                <td><form:errors path="apellido" cssClass="error" /></td>
            </tr>
            <tr>
                <td><form:label path="fechaDeNacimiento">Fecha de Nacimiento:</form:label></td>
                <td><form:input path="fechaDeNacimiento" type="date"/></td>
                <td><form:errors path="fechaDeNacimiento" cssClass="error" /></td>
            </tr>
            <tr>
                <td colspan="3"><button type="submit">Registrar</button></td>
            </tr>
        </table>
    </form:form>
</div>

<div class="formulario">
    <h1>Login</h1>
    <form:form method="POST" action="/procesa/login" modelAttribute="loginUsuario">
        <table>
            <tr>
                <td><form:label path="correo">Correo electronico:</form:label></td>
                <td><form:input path="correo"/></td>
                <td><form:errors path="correo" cssClass="error" /></td>
            </tr>
            <tr>
                <td><form:label path="contrasenia">Contraseña:</form:label></td>
                <td><form:password path="contrasenia" /></td>
                <td><form:errors path="contrasenia" cssClass="error" /></td>
            </tr>
            <tr>
                <td colspan="3"><button type="submit">Iniciar Sesión</button></td>
            </tr>
        </table>
    </form:form>
</div>
</body>
</html>

