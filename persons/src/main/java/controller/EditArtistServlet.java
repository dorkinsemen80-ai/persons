package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import dao.ArtistDbDAO;
import dao.AlbumDbDAO;
import domain.Artist;
import domain.Album;
import exception.DAOException;
//лаба7
@WebServlet("/editArtist")
public class EditArtistServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public EditArtistServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        
        if (idParam != null) {
            try {
                Long id = Long.parseLong(idParam);
                ArtistDbDAO artistDao = new ArtistDbDAO();
                AlbumDbDAO albumDao = new AlbumDbDAO();
                
                Artist artist = artistDao.findById(id);
                List<Album> albums = albumDao.findAll();
                
                request.setAttribute("artist", artist);
                request.setAttribute("albums", albums);
                request.getRequestDispatcher("/views/editArtist.jsp").forward(request, response);
                
            } catch (DAOException | NumberFormatException e) {
                e.printStackTrace();
                response.sendRedirect(request.getContextPath() + "/artists");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/artists");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String fullName = request.getParameter("fullName");
            String pseudonym = request.getParameter("pseudonym");
            String birthDate = request.getParameter("birthDate");
            String country = request.getParameter("country");
            String albumStr = request.getParameter("album");
            
            Long idAlbum = null;
            if (albumStr != null && !albumStr.isEmpty() && !albumStr.equals("Выберите альбом")) {
                try {
                    int index1 = albumStr.indexOf('=');
                    int index2 = albumStr.indexOf(",");
                    if (index1 > 0 && index2 > index1) {
                        String idStr = albumStr.substring(index1 + 1, index2).trim();
                        idAlbum = Long.parseLong(idStr);
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
            
            ArtistDbDAO dao = new ArtistDbDAO();
            Artist artist = dao.findById(id);
            artist.setFullName(fullName);
            artist.setPseudonym(pseudonym);
            artist.setBirthDate(birthDate);
            artist.setCountry(country);
            artist.setIdAlbum(idAlbum);
            
            dao.update(artist);
            
        } catch (DAOException | NumberFormatException e) {
            e.printStackTrace();
        }
        
        response.sendRedirect(request.getContextPath() + "/artists");
    }
}