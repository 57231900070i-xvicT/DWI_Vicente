<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Iniciar sesión</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>
        <div id="form_registro">
            <h2>Iniciar sesión</h2>

            <% if (request.getAttribute("error") != null) { %>
            <p class="msg-error"><%= request.getAttribute("error")%></p>
            <% } %>

            <form method="post" action="Login">
                <input type="email"    name="tfCorreo"   placeholder="Correo"      required />
                <input type="password" name="tfPassword" placeholder="Contraseña" required />
                <input type="submit" value="Entrar" />
            </form>

            <p class="texto-enlace">¿No tienes cuenta? <a href="registro.jsp">Regístrate</a></p>
        </div>
    </body>
</html>
