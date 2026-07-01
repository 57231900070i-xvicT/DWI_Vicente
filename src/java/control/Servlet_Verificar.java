package control;

import dao.DAOUsuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Verificar")
public class Servlet_Verificar extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String correo = request.getParameter("correo");
        if (correo != null && !correo.isBlank()) 
        {
            request.setAttribute("correoRegistrado", correo);
        }

        getServletContext().getRequestDispatcher("/verificacion.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String correo = request.getParameter("tfCorreo");
        String codigo = request.getParameter("tfCodigo");

        DAOUsuario dao = new DAOUsuario();

        boolean ok = correo != null && !correo.isBlank()
                  && codigo != null && !codigo.isBlank()
                  && dao.verificarCuenta(correo, codigo);

        request.setAttribute("verificado", ok);
        request.setAttribute("correoRegistrado", correo);

        if (!ok) 
        {
            request.setAttribute("error", "Código incorrecto o cuenta ya verificada.");
        }

        getServletContext().getRequestDispatcher("/verificacion.jsp").forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}