package controller;

import dao.AlbumDbDAO;
import dao.ConnectionProperty;
import domain.Album;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/album")
public class AlbumServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        AlbumDbDAO dao = new AlbumDbDAO();
        try {
            List<Album> albums = dao.findAll();
            request.setAttribute("albums", albums); // Передаем список в JSP
            request.getRequestDispatcher("/album.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}