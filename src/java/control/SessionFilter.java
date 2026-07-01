package control;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*") 
public class SessionFilter implements Filter 
{
    
    private static final String[] PUBLICAS = 
    {
        "/login.jsp",
        "/registro.jsp",
        "/verificacion.jsp",
        "/Login",
        "/Registro",
        "/Verificar",
        "/estilo/" 
    };

   @Override
public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
        throws IOException, ServletException {

    HttpServletRequest request = (HttpServletRequest) req;
    HttpServletResponse response = (HttpServletResponse) res;

    String uri = request.getRequestURI();
    String contextPath = request.getContextPath();
    String path = uri.substring(contextPath.length());

    boolean esPublica = false;
    for (String p : PUBLICAS) 
    {
        if (path.startsWith(p)) 
        {
            esPublica = true;
            break;
        }
    }

    HttpSession session = request.getSession(false);
    boolean sesionActiva = (session != null && session.getAttribute("usuario") != null);

    if (esPublica || sesionActiva) 
    {
        if (!esPublica) 
        {
            response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
            response.setHeader("Pragma", "no-cache");
            response.setDateHeader("Expires", 0);
        }
        chain.doFilter(req, res);
    } else 
    {
        response.sendRedirect(contextPath + "/login.jsp");
    }
}
}