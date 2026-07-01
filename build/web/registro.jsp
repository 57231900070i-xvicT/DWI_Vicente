<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Crear cuenta</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>
        <div id="form_registro">
            <h2>Crear cuenta</h2>

            <% if (request.getAttribute("error") != null) { %>
            <p class="msg-error"><%= request.getAttribute("error")%></p>
            <% } %>
            <% if (request.getAttribute("mensaje") != null) { %>
            <p class="msg-ok"><%= request.getAttribute("mensaje")%></p>
            <% } %>

            <form method="post" action="Registro">
                <input type="text"     name="tfNombres"   placeholder="Nombre(s)"          required />
                <input type="text"     name="tfApellido1" placeholder="Apellido paterno"   required />
                <input type="text"     name="tfApellido2" placeholder="Apellido materno"   required />
                <input type="email"    name="tfCorreo"    placeholder="Correo"             required />
                <input type="password" name="tfPassword"  placeholder="Contraseña" minlength="6" required />
                <input type="submit" value="Registrarme" />
            </form>

            <p class="texto-enlace">¿Ya tienes cuenta? <a href="login.jsp">Inicia sesión</a></p>
        </div>
    </body>
</html>
