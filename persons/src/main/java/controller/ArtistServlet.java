package controller;

import dao.ArtistDbDAO;
import dao.AlbumDbDAO;
import domain.Artist;
import domain.Album;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/artist")
public class ArtistServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        ArtistDbDAO artistDao = new ArtistDbDAO();
        AlbumDbDAO albumDao = new AlbumDbDAO();
        
        try {
            List<Artist> artists = artistDao.findAll();
            List<Album> albums = albumDao.findAll();
            
            request.setAttribute("artists", artists);
            request.setAttribute("albums", albums); // Для выпадающего списка в форме
            
            request.getRequestDispatcher("/artist.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}