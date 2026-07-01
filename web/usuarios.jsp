<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Usuario"%>
<%@page import="modelo.Rol"%>
<%@page import="dao.DAOUsuario"%>
<%@page import="dao.DAORol"%>
<%@page import="java.util.ArrayList"%>

<%
    DAOUsuario daoUsuario = new DAOUsuario();
    DAORol daoRol = new DAORol();

    ArrayList<Usuario> todos = daoUsuario.listar();
    ArrayList<Rol> roles = daoRol.listar();

    Usuario edit = (Usuario) request.getAttribute("edit");
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Administración de usuarios</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>

        <div style="text-align:right; padding: 15px 60px;">
            Sesión: <strong><%= session.getAttribute("rol")%></strong>
            &nbsp;|&nbsp;
            <a href="<%= request.getContextPath()%>/Logout">Cerrar sesión</a>
        </div>

        <% if (edit != null) { %>
        <div id="form_registro">
            <h2>Editar usuario</h2>
            <form method="post" action="SUsuario">
                <input type="hidden" name="accion" value="Modificar"/>
                <input type="hidden" name="tfId" value="<%= edit.getIdUsuario()%>"/>

                <input type="text" name="tfNombres"   value="<%= edit.getNombres()%>"   placeholder="Nombre(s)" required />
                <input type="text" name="tfApellido1" value="<%= edit.getApellido1()%>" placeholder="Apellido paterno" required />
                <input type="text" name="tfApellido2" value="<%= edit.getApellido2()%>" placeholder="Apellido materno" required />

                <select name="tfIdRol" required style="width:100%; margin-bottom:12px; padding:10px; border-radius:8px; border:1px solid #D8D4F2;">
                    <% for (Rol r : roles) { %>
                    <option value="<%= r.getIdRol()%>" <%= (r.getIdRol() == edit.getIdRol()) ? "selected" : ""%>>
                        <%= r.getNombreRol()%>
                    </option>
                    <% } %>
                </select>

                <select name="tfEstado" required style="width:100%; margin-bottom:12px; padding:10px; border-radius:8px; border:1px solid #D8D4F2;">
                    <% for (String est : new String[]{"activo", "inactivo", "rechazado"}) { %>
                    <option value="<%= est%>" <%= est.equals(edit.getEstado()) ? "selected" : ""%>><%= est%></option>
                    <% } %>
                </select>

                <input type="submit" value="Guardar cambios" />
            </form>
        </div>
        <% } %>

        <br><br>
        <table border="0">
            <caption>Usuarios registrados</caption>
            <thead>
                <tr>
                    <th>Nombre</th>
                    <th>Correo</th>
                    <th>Rol</th>
                    <th>Verificado</th>
                    <th>Estado</th>
                    <th colspan="5">Opciones</th>
                </tr>
            </thead>
            <tbody>
                <% for (Usuario u : todos) {%>
                <tr>
                    <td><%= u.getNombreCompleto()%></td>
                    <td><%= u.getCorreo()%></td>
                    <td><%= u.getNombreRol()%></td>
                    <td><%= u.isVerificado() ? "Sí" : "No"%></td>
                    <td><%= u.getEstado()%></td>

                    <td>
                        <form method="post" action="SUsuario">
                            <input type="hidden" name="accion" value="Aprobar"/>
                            <input type="hidden" name="tfId" value="<%= u.getIdUsuario()%>"/>
                            <input class="btn-editar" type="submit" value="Aprobar"/>
                        </form>
                    </td>
                    <td>
                        <form method="post" action="SUsuario">
                            <input type="hidden" name="accion" value="Rechazar"/>
                            <input type="hidden" name="tfId" value="<%= u.getIdUsuario()%>"/>
                            <input class="btn-eliminar" type="submit" value="Rechazar"/>
                        </form>
                    </td>
                    <td>
                        <form method="post" action="SUsuario">
                            <input type="hidden" name="accion" value="Inactivar"/>
                            <input type="hidden" name="tfId" value="<%= u.getIdUsuario()%>"/>
                            <input class="btn-editar" type="submit" value="Inactivar"/>
                        </form>
                    </td>
                    <td>
                        <a class="btn-editar" href="SUsuario?accion=EditarForm&tfId=<%= u.getIdUsuario()%>">Editar</a>
                    </td>
                    <td>
                        <form method="post" action="SUsuario" onsubmit="return confirm('¿Eliminar este usuario?');">
                            <input type="hidden" name="accion" value="Eliminar"/>
                            <input type="hidden" name="tfId" value="<%= u.getIdUsuario()%>"/>
                            <input class="btn-eliminar" type="submit" value="Eliminar"/>
                        </form>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>

    </body>
</html>
        </table>

    </body>
</html>