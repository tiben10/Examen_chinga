package servlet;

import dao.UsuarioTestJpaController;
import dto.UsuarioTest;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import util.CifradoCesar;

@WebServlet(name = "ProcesoCifrado", urlPatterns = {"/ProcesoCifrado"})
public class ProcesoCifrado extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        // 1. Instanciar JPA (Usando el nombre de tu Persistence Unit)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Cripto001PU");
        UsuarioTestJpaController jpa = new UsuarioTestJpaController(emf);
        
        // 2. Recibir datos del Frontend
        String login = request.getParameter("login");
        String passwordCifrado = request.getParameter("passwordCifrado");

        try (PrintWriter out = response.getWriter()) {
            // 3. Validar contra la base de datos
            UsuarioTest usuLogueado = jpa.validar(login, passwordCifrado);

            if (usuLogueado != null) {
                // LOGIN EXITOSO: Listar usuarios
                List<UsuarioTest> listaUsuarios = jpa.findUsuarioTestEntities();
                
                out.println("<h2>Bienvenido, " + usuLogueado.getNombUsua() + "</h2>");
                out.println("<h3>Lista de Usuarios Registrados:</h3>");
                out.println("<table border='1' style='width:100%; border-collapse: collapse; text-align: center;'>");
                out.println("<tr style='background-color: #ddd;'>");
                out.println("<th>Código</th><th>Login</th><th>Password (Descifrado)</th>");
                out.println("</tr>");

                for (UsuarioTest u : listaUsuarios) {
                    // AQUÍ ESTÁ EL TRUCO: Desciframos antes de mostrar
                    String claveClara = CifradoCesar.descifrar(u.getPassUsua());
                    
                    out.println("<tr>");
                    out.println("<td>" + u.getCodiUsua() + "</td>");
                    out.println("<td>" + u.getNombUsua() + "</td>");
                    out.println("<td>" + claveClara + "</td>"); // Mostramos la clave real
                    out.println("</tr>");
                }
                out.println("</table>");
                
            } else {
                // LOGIN FALLIDO
                out.print("<span style='color:red;'>Error: Usuario o clave incorrectos.</span>");
            }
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
}