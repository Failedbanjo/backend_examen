package org.examen.backend_examen.servlets;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
/**
 * autor: Jair Patiño
 * fecha: 07/12/2025
 * descripción: Servlet adicional solicitado.
 * Muestra un reporte simple del estado del servidor (ping).
 */
@WebServlet(name = "ReporteServlet", urlPatterns = {"/reportestatus"})
public class ReporteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h1>Estado del Backend: ACTIVO</h1>");
        out.println("<p>El sistema está listo para recibir peticiones REST.</p>");
                out.println("</body></html>");
    }
}
