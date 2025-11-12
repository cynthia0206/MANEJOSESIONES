package com.cynthia.aplicacionweb.manejosesiones.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet({"/Logout", "/Logout.html"})
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");
        
        session.invalidate();
        
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Sesión Cerrada</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; text-align: center; }");
            out.println("h1 { color: green; font-weight: bold; }");
            out.println("p { font-size: 18px; color: green; }");
            out.println("a { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: green; color: white; text-decoration: none; border-radius: 5px; }");
            out.println("a:hover { background-color: darkgreen; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>¡Sesión Cerrada, " + (username != null ? username : "usuario") + "!</h1>");
            out.println("<p>Tu sesión ha sido cerrada correctamente.</p>");
            out.println("<a href='" + request.getContextPath() + "/'> Volver al Inicio</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
