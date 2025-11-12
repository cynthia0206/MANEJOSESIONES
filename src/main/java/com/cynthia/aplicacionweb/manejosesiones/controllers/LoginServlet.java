package com.cynthia.aplicacionweb.manejosesiones.controllers;

import com.cynthia.aplicacionweb.manejosesiones.services.LoginCounterService;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginService;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginServiceSessionImplement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet({"/Login", "/Login.html"})
public class LoginServlet extends HttpServlet {
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Login</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Formulario de Login</h1>");
            out.println("<form method='POST'>");
            out.println("<label>Usuario:</label>");
            out.println("<input type='text' name='username' required><br><br>");
            out.println("<label>Contraseña:</label>");
            out.println("<input type='password' name='password' required><br><br>");
            out.println("<input type='submit' value='Iniciar Sesión'>");
            out.println("</form>");
            out.println("<a href='/manejosesiones/'>Volver</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            LoginService loginService = new LoginServiceSessionImplement();
            loginService.setUsername(request, username);
            
            LoginCounterService counterService = new LoginCounterService();
            counterService.incrementarContador(request);
            int totalLogins = counterService.obtenerContador(request);
            
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset='UTF-8'>");
                out.println("<title>Bienvenida</title>");
                out.println("<style>");
                out.println("body { font-family: Arial, sans-serif; text-align: center; }");
                out.println("h1 { color: green; font-weight: bold; }");
                out.println("p { font-size: 18px; color: green; }");
                out.println(".counter { font-size: 16px; color: orange; font-weight: bold; margin-top: 20px; }");
                out.println("a { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: green; color: white; text-decoration: none; border-radius: 5px; }");
                out.println("a:hover { background-color: darkgreen; }");
                out.println("</style>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>¡Bienvenido, " + username + "!</h1>");
                out.println("<p>Has iniciado sesión correctamente.</p>");
                out.println("<div class='counter'>Has iniciado sesión " + totalLogins + " veces</div>");
                out.println("<a href='" + request.getContextPath() + "/'> Ir al Inicio</a>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset='UTF-8'>");
                out.println("<title>Login Error</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Credenciales incorrectas</h1>");
                out.println("<p>Usuario o contraseña incorrectos. Intente nuevamente.</p>");
                out.println("<a href='" + request.getContextPath() + "/Login'>Volver al Login</a>");
                out.println("</body>");
                out.println("</html>");
            }
        }
    }
}
