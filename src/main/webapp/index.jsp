<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Portal de Registro | Proyecto Maven</title>
    <link rel="stylesheet" type="text/css" href="estilos.css">
</head>
<body>

    <div class="container">
        <h2>Crear Cuenta</h2>
        <span class="subtitle">Ingresa tus datos para continuar</span>
        
        <form action="registro" method="POST">
            <div class="form-group">
                <label for="nombre">Nombre Completo</label>
                <input type="text" id="nombre" name="nombre" placeholder="Ej. Carlos Mendoza" required>
            </div>

            <div class="form-group">
                <label for="correo">Correo Electrónico</label>
                <input type="email" id="correo" name="correo" placeholder="carlos@ejemplo.com" required>
            </div>

            <button type="submit">Registrarse por POST 📤</button>
        </form>

        <div class="links-container">
            <a href="registro?nombre=Invitado&correo=anonimo@correo.com">Ingresar rápido con cuenta de Invitado (GET) 📥</a>
        </div>
    </div>

</body>
</html>