package controller;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

//пепе

@WebServlet("/PersonsServlet")
public class PersonsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public PersonsServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter writer = response.getWriter();
        try {
            writer.println("<!DOCTYPE html>");
            writer.println("<html><head><meta charset='UTF-8'><title>PersonsServlet</title></head><body>");
            writer.println("<h2>Привет PersonsServlet</h2>");
            writer.println("</body></html>");
        } finally {
            writer.close();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}