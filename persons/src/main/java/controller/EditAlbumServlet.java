package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import dao.AlbumDbDAO;
import domain.Album;
import exception.DAOException;
//лаба7
@WebServlet("/editAlbum")
public class EditAlbumServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public EditAlbumServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null) {
            try {
                Long id = Long.parseLong(idParam);
                AlbumDbDAO dao = new AlbumDbDAO();
                Album album = dao.findById(id);
                
                request.setAttribute("album", album);
                request.getRequestDispatcher("/views/editAlbum.jsp").forward(request, response);
                
            } catch (DAOException | NumberFormatException e) {
                e.printStackTrace();
                response.sendRedirect(request.getContextPath() + "/albums");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/albums");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String title = request.getParameter("title");
            String releaseYearStr = request.getParameter("releaseYear");
            String trackCountStr = request.getParameter("trackCount");
            
            Integer releaseYear = null;
            Integer trackCount = null;
            
            if (releaseYearStr != null && !releaseYearStr.isEmpty()) {
                releaseYear = Integer.parseInt(releaseYearStr);
            }
            if (trackCountStr != null && !trackCountStr.isEmpty()) {
                trackCount = Integer.parseInt(trackCountStr);
            }
            
            AlbumDbDAO dao = new AlbumDbDAO();
            Album album = dao.findById(id);
            album.setTitle(title);
            album.setReleaseYear(releaseYear);
            album.setTrackCount(trackCount);
            
            dao.update(album);
            
        } catch (DAOException | NumberFormatException e) {
            e.printStackTrace();
        }
        
        response.sendRedirect(request.getContextPath() + "/albums");
    }
}