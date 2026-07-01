<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Verificar cuenta</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>
        <div id="form_registro">

            <% Boolean verificado = (Boolean) request.getAttribute("verificado"); %>

            <% if (verificado != null && verificado) { %>

                <h2>Cuenta verificada</h2>
                <p class="msg-ok">¡Tu cuenta fue verificada correctamente!</p>
                <p class="texto-enlace"><a href="login.jsp">Iniciar sesión</a></p>

            <% } else { %>

                <h2>Verifica tu cuenta</h2>

                <% if (request.getAttribute("mensaje") != null) { %>
                    <p class="msg-ok"><%= request.getAttribute("mensaje") %></p>
                <% } %>

                <% if (request.getAttribute("error") != null) { %>
                    <p class="msg-error"><%= request.getAttribute("error") %></p>
                <% } %>

                <form method="post" action="Verificar">
                    <input type="email" name="tfCorreo" placeholder="Correo"
                           value="<%= request.getAttribute("correoRegistrado") != null ? request.getAttribute("correoRegistrado") : "" %>"
                           required />
                    <input type="text" name="tfCodigo" placeholder="Código de 6 dígitos"
                           maxlength="6" pattern="\d{6}" inputmode="numeric" required />
                    <input type="submit" value="Verificar cuenta" />
                </form>

            <% } %>
        </div>
    </body>
</html>