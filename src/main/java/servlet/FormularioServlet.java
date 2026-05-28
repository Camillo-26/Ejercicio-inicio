package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/registro")
public class FormularioServlet extends HttpServlet {

    // Método para procesar tanto GET como POST usando una sola plantilla estilizada
    private void enviarRespuestaEstilizada(HttpServletResponse response, String metodo, String nombre, String correo) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='es'>");
            out.println("<head>");
            out.println("    <meta charset='UTF-8'>");
            out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("    <title>Registro Exitoso | Proyecto Maven</title>");
            out.println("    <style>");
            out.println("        @import url('https://fonts.googleapis.com/css2?family=Inter:wght=400;500;600;700&display=swap');");
            out.println("        * { margin: 0; padding: 0; box-sizing: border-box; font-family: 'Inter', sans-serif; }");
            out.println("        body { min-height: 100vh; background: radial-gradient(circle at 50% 50%, #1e3a8a 0%, #0f172a 100%); display: flex; justify-content: center; align-items: center; padding: 24px; }");
            out.println("        .container { background-color: #ffffff; width: 100%; max-width: 440px; padding: 40px; border-radius: 16px; box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 20px 25px -5px rgba(0, 0, 0, 0.15); text-align: center; }");
            out.println("        .success-icon { font-size: 48px; margin-bottom: 16px; display: inline-block; animation: scaleUp 0.4s ease; }");
            out.println("        h2 { color: #0f172a; font-size: 24px; font-weight: 700; margin-bottom: 8px; letter-spacing: -0.5px; }");
            out.println("        .subtitle { display: block; color: #64748b; font-size: 14px; margin-bottom: 28px; }");
            out.println("        .data-box { background-color: #f8fafc; border: 1.5px solid #e2e8f0; border-radius: 12px; padding: 20px; text-align: left; margin-bottom: 28px; }");
            out.println("        .data-item { margin-bottom: 12px; }");
            out.println("        .data-item:last-child { margin-bottom: 0; }");
            out.println("        .label { font-size: 11px; font-weight: 700; color: #64748b; text-transform: uppercase; letter-spacing: 0.5px; display: block; margin-bottom: 2px; }");
            out.println("        .value { font-size: 15px; font-weight: 500; color: #0f172a; word-break: break-all; }");
            out.println("        .btn-back { display: block; width: 100%; padding: 14px; background-color: #2563eb; color: #ffffff; text-decoration: none; border-radius: 10px; font-size: 15px; font-weight: 600; box-shadow: 0 4px 12px rgba(37, 99, 235, 0.25); transition: all 0.2s ease; }");
            out.println("        .btn-back:hover { background-color: #1d4ed8; box-shadow: 0 6px 20px rgba(37, 99, 235, 0.35); }");
            out.println("        @keyframes scaleUp { from { transform: scale(0.8); opacity: 0; } to { transform: scale(1); opacity: 1; } }");
            out.println("    </style>");
            out.println("</head>");
            out.println("<body>");
            out.println("    <div class='container'>");
            out.println("        <span class='success-icon'>🎉</span>");
            out.println("        <h2>¡Procesado con Éxito!</h2>");
            out.println("        <span class='subtitle'>Datos recibidos mediante método <strong>" + metodo + "</strong></span>");
            out.println("        <div class='data-box'>");
            out.println("            <div class='data-item'>");
            out.println("                <span class='label'>Nombre Guardado</span>");
            out.println("                <span class='value'>" + (nombre != null ? nombre : "No provisto") + "</span>");
            out.println("            </div>");
            out.println("            <div class='data-item'>");
            out.println("                <span class='label'>Correo Guardado</span>");
            out.println("                <span class='value'>" + (correo != null ? correo : "No provisto") + "</span>");
            out.println("            </div>");
            out.println("        </div>");
            out.println("        <a href='index.jsp' class='btn-back'>Volver al Formulario</a>");
            out.println("    </div>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        enviarRespuestaEstilizada(response, "GET 📥", nombre, correo);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Asegurar codificación UTF-8 para que no se rompan las tildes ni la 'ñ'
        request.setCharacterEncoding("UTF-8");
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        enviarRespuestaEstilizada(response, "POST 📤", nombre, correo);
    }
}