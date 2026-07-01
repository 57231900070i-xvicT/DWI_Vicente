package control;

import dao.DAOUsuario;
import modelo.Usuario;
import util.EmailUtil;
import util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Registro")
public class Servlet_Registro extends HttpServlet

{

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    
    {
        response.setContentType("text/html;charset=UTF-8");

        if (!"POST".equalsIgnoreCase(request.getMethod())) 
        
        {
            getServletContext().getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        DAOUsuario dao = new DAOUsuario();

        String nombres   = request.getParameter("tfNombres");
        String apellido1 = request.getParameter("tfApellido1");
        String apellido2 = request.getParameter("tfApellido2");
        String correo    = request.getParameter("tfCorreo");
        String password  = request.getParameter("tfPassword");

        if (correo == null || correo.isBlank() || password == null || password.isBlank()) 
        
        {
            request.setAttribute("error", "Completa todos los campos.");
            getServletContext().getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        if (dao.correoExiste(correo)) 
        
       {
            request.setAttribute("error", "Ese correo ya está registrado.");
            getServletContext().getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        Usuario u = new Usuario();
        u.setNombres(nombres);
        u.setApellido1(apellido1);
        u.setApellido2(apellido2);
        u.setCorreo(correo);
        u.setContrasena(PasswordUtil.encriptar(password));
        u.setIdRol(1);

        String codigo = PasswordUtil.generarCodigoVerificacion();
        u.setTokenVerificacion(codigo);

        boolean ok = dao.registrar(u);

        if (ok) 
        
        {
            EmailUtil.enviarCorreoVerificacion(correo, codigo);
            request.setAttribute("mensaje", "Registro exitoso. Revisa tu correo e ingresa el código de verificación.");
            request.setAttribute("correoRegistrado", correo);
            getServletContext().getRequestDispatcher("/verificacion.jsp").forward(request, response);
            return;
        } else 
        
        {
            request.setAttribute("error", "No se pudo completar el registro, intenta de nuevo.");
            getServletContext().getRequestDispatcher("/registro.jsp").forward(request, response);
        }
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
        return "Short description";
    }
}