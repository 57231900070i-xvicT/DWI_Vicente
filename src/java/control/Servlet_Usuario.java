package control;

import dao.DAOUsuario;
import modelo.Usuario;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/SUsuario")
public class Servlet_Usuario extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Verificar sesión y rol
        HttpSession session = request.getSession(false);
        String rol = (session != null)
                ? (String) session.getAttribute("rol")
                : null;

        if (!"superusuario".equals(rol)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        DAOUsuario dao = new DAOUsuario();
        String accion = request.getParameter("accion");
        String ctx = request.getContextPath();

        // Si no hay acción, mostrar la página de usuarios
        if (accion == null || accion.isEmpty()) {
            RequestDispatcher rd = request.getRequestDispatcher("/usuarios.jsp");
            rd.forward(request, response);
            return;
        }

        if ("Aprobar".equals(accion)) {

            dao.cambiarEstado(
                    Integer.parseInt(request.getParameter("tfId")),
                    "activo"
            );

            response.sendRedirect(ctx + "/SUsuario");
            return;

        } else if ("Rechazar".equals(accion)) {

            dao.cambiarEstado(
                    Integer.parseInt(request.getParameter("tfId")),
                    "rechazado"
            );

            response.sendRedirect(ctx + "/SUsuario");
            return;

        } else if ("Inactivar".equals(accion)) {

            dao.cambiarEstado(
                    Integer.parseInt(request.getParameter("tfId")),
                    "inactivo"
            );

            response.sendRedirect(ctx + "/SUsuario");
            return;

        } else if ("Eliminar".equals(accion)) {

            dao.eliminar(
                    Integer.parseInt(request.getParameter("tfId"))
            );

            response.sendRedirect(ctx + "/SUsuario");
            return;

        } else if ("Modificar".equals(accion)) {

            Usuario u = new Usuario();

            u.setIdUsuario(
                    Integer.parseInt(request.getParameter("tfId"))
            );
            u.setNombres(request.getParameter("tfNombres"));
            u.setApellido1(request.getParameter("tfApellido1"));
            u.setApellido2(request.getParameter("tfApellido2"));
            u.setIdRol(
                    Integer.parseInt(request.getParameter("tfIdRol"))
            );
            u.setEstado(request.getParameter("tfEstado"));

            dao.actualizar(u);

            response.sendRedirect(ctx + "/SUsuario");
            return;

        } else if ("EditarForm".equals(accion)) {

            Usuario edit = dao.buscarPorId(
                    Integer.parseInt(request.getParameter("tfId"))
            );

            request.setAttribute("edit", edit);

            RequestDispatcher rd = request.getRequestDispatcher("/usuarios.jsp");
            rd.forward(request, response);
            return;
        }

        // Acción no válida
        response.sendRedirect(ctx + "/SUsuario");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet para administrar usuarios";
    }
}