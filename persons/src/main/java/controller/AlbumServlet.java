package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import dao.AlbumDbDAO;
import domain.Album;
import exception.DAOException;

@WebServlet("/albums")
public class AlbumServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AlbumServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        AlbumDbDAO dao = new AlbumDbDAO();
        List<Album> albums = null;
        
        try {
            albums = dao.findAll();
            request.setAttribute("albums", albums);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServletException("Database error", e);
        }
        
        request.getRequestDispatcher("/album.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        AlbumDbDAO dao = new AlbumDbDAO();
        
        String title = request.getParameter("inputAlbumTitle");
        Album newAlbum = new Album(title);
        
        try {
            Long index = dao.insert(newAlbum);
            System.out.println("Adding result: " + index);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServletException("Database error", e);
        }
        
        doGet(request, response);
    }
}