<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Modificar Empleado</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <h2>Modificar Datos del Empleado</h2>
    <hr>

    <!-- Formulario para enviar los datos modificados -->
    <form action="controlador" method="POST">
        <input type="hidden" name="accion" value="actualizar">

        <!-- El DNI es la clave primaria, no se  modifica -->
        <label>DNI (No modificable):</label>
        <input type="text" name="dni" value="${empleado.dni}" readonly style="background-color: #eee;"><br><br>

        <label for="nombre">Nombre:</label>
        <input type="text" id="nombre" name="nombre" value="${empleado.nombre}" required><br><br>

        <label for="sexo">Sexo (H/M):</label>
        <input type="text" id="sexo" name="sexo" value="${empleado.sexo}" maxlength="1" required><br><br>

        <label for="categoria">Categoría (1-10):</label>
        <input type="number" id="categoria" name="categoria" value="${empleado.categoria}" required><br><br>

        <label for="anyosTrabajados">Años Trabajados:</label>
        <input type="number" id="anyosTrabajados" name="anyosTrabajados" value="${empleado.anyosTrabajados}" required><br><br>

        <button type="submit">Guardar Cambios</button>
    </form>

    <br>
    <a href="index.jsp"><button>Volver al Menú Principal</button></a>
</body>
</html>