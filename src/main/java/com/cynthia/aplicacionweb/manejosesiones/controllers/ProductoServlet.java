package com.cynthia.aplicacionweb.manejosesiones.controllers;

import com.cynthia.aplicacionweb.manejosesiones.models.Producto;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginService;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginServiceSessionImplement;
import com.cynthia.aplicacionweb.manejosesiones.services.ProductoService;
import com.cynthia.aplicacionweb.manejosesiones.services.ProductoServiceImplement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

@WebServlet({"/Productos", "/Productos.html"})
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        LoginService loginService = new LoginServiceSessionImplement();
        Optional<String> username = loginService.getUsername(req);
        boolean isAuthenticated = username.isPresent();

        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Lista de productos</title>");
            out.println("<style>");
            out.println("body { color: green; font-family: Arial, sans-serif; }");
            out.println("h1 { color: green; text-align: center; }");
            out.println("table { ");
            out.println("  background-color: orange; ");
            out.println("  border-collapse: collapse;");
            out.println("  width: 80%;");
            out.println("  margin: 20px auto;");
            out.println("  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);");
            out.println("}");
            out.println("th { ");
            out.println("  background-color: #FF8C00;");
            out.println("  color: #004d00;");
            out.println("  font-weight: bold;");
            out.println("  padding: 15px;");
            out.println("  text-align: left;");
            out.println("  border: 2px solid #004d00;");
            out.println("}");
            out.println("td { ");
            out.println("  background-color: #FFA500;");
            out.println("  color: #004d00;");
            out.println("  padding: 12px 15px;");
            out.println("  border: 1px solid #004d00;");
            out.println("}");
            out.println("tr:hover { background-color: #FFB84D !important; }");
            out.println("a { color: green; text-decoration: none; font-weight: bold; }");
            out.println("a:hover { text-decoration: underline; }");
            out.println("p { color: green; font-weight: bold; text-align: center; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Lista de productos</h1>");
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Nombre</th>");
            out.println("<th>Categoría</th>");
            if (isAuthenticated) {
                out.println("<th>Precio</th>");
            }
            out.println("</tr>");

            productos.forEach(p -> {
                out.println("<tr>");
                out.println("<td>" + p.getIdProducto() + "</td>");
                out.println("<td>" + p.getNombre() + "</td>");
                out.println("<td>" + p.getCategoria() + "</td>");
                if (isAuthenticated) {
                    out.println("<td>$" + p.getPrecio() + "</td>");
                }
                out.println("</tr>");
            });

            out.println("</table>");
            out.println("<br>");
            if (!isAuthenticated) {
                out.println("<p style='color: green;'><strong>Debes iniciar sesión para ver los precios</strong></p>");
            } else {
                out.println("<p style='color: green;'>Bienvenido, " + username.get() + "</p>");
            }
            out.println("<a href='" + req.getContextPath() + "/'>Volver</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
