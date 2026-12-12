package abid.modul12;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProsesServlet", urlPatterns = {"/ProsesServlet"})
public class ProsesServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String nama = request.getParameter("nama_input");
        String email = request.getParameter("email_input");
        String jk = request.getParameter("jk_input");
        String jenjang = request.getParameter("jp_input");
        String saran = request.getParameter("kritik_saran");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='id'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Hasil Proses Servlet</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");
            out.println("<h1>Data Diproses oleh Java Servlet</h1>");
            out.println("<p><strong>Nama:</strong> " + nama + "</p>");
            out.println("<p><strong>Email:</strong> " + email + "</p>");
            out.println("<p><strong>Jenis Kelamin:</strong> " + jk + "</p>");
            out.println("<p><strong>Jenjang Pendidikan:</strong> " + jenjang + "</p>");
            out.println("<p><strong>Kritik & Saran:</strong> " + saran + "</p>");
            out.println("<br><a href='index.html'>Kembali ke Form</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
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
        return "Servlet Pemroses Form Praktikan";
    }
}