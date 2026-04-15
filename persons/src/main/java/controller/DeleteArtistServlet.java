package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import dao.ArtistDbDAO;
import exception.DAOException;
//лаба7
@WebServlet("/deleteArtist")
public class DeleteArtistServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public DeleteArtistServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                Long id = Long.parseLong(idParam);
                ArtistDbDAO dao = new ArtistDbDAO();
                dao.delete(id);
            } catch (DAOException | NumberFormatException e) {
                e.printStackTrace();
            }
        }
        
        // Перенаправляем обратно на страницу музыкантов
        response.sendRedirect(request.getContextPath() + "/artists");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}