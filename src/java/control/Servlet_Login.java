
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


@WebServlet("/Login")
public class Servlet_Login extends HttpServlet 

{    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        response.setContentType("text/html;charset=UTF-8");

        String correo = request.getParameter("tfCorreo");
        String password = request.getParameter("tfPassword");

        if (correo == null || password == null)
        {
            getServletContext().getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        DAOUsuario dao = new DAOUsuario();
        Usuario u = dao.autenticar(correo, password);

        String error = null;
        if (u == null) 
        {
            error = "Correo o contraseña incorrectos.";
        } else if (!u.isVerificado()) {
            error = "Debes verificar tu correo antes de iniciar sesión.";
        } else if ("inactivo".equals(u.getEstado())) {
            error = "Tu cuenta está pendiente de aprobación por un administrador.";
        } else if ("rechazado".equals(u.getEstado())) {
            error = "Tu solicitud de registro fue rechazada.";
        }

        if (error != null) 
        
        {
            request.setAttribute("error", error);
            getServletContext().getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("usuario", u);
        session.setAttribute("rol", u.getNombreRol());

        if ("superusuario".equals(u.getNombreRol()))
        
        {
            response.sendRedirect(request.getContextPath() + "/SUsuario");
        } else 
        
        {
            response.sendRedirect(request.getContextPath() + "/SAlumno");
        }
    }
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
