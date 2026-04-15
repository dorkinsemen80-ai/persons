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

/**
 * Servlet implementation class ArtistServlet
 */
@WebServlet("/artists")
public class ArtistServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ArtistServlet() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     * Отображение списка музыкантов и формы добавления
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        ArtistDbDAO daoArtist = new ArtistDbDAO();
        AlbumDbDAO daoAlbum = new AlbumDbDAO();
        
        List<Artist> artists = null;
        List<Album> albums = null;
        
        try {
            // Загружаем список альбомов для выпадающего списка
            albums = daoAlbum.findAll();
            request.setAttribute("albums", albums);
        } catch (DAOException e) {
            e.printStackTrace();
        }
        
        try {
            // Загружаем список музыкантов
            artists = daoArtist.findAll();
            
            // Для каждого музыканта загружаем связанный альбом
            for (Artist artist : artists) {
            	artist.setAlbum(daoAlbum.findById(artist.getIdAlbum(), albums));
            }
            
            request.setAttribute("artists", artists);
        } catch (DAOException e) {
            e.printStackTrace();
        }
        
        request.getRequestDispatcher("/artist.jsp").forward(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     * ДОБАВЛЕНИЕ НОВОГО МУЗЫКАНТА
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        ArtistDbDAO dao = new ArtistDbDAO();
        
        // Получаем данные из формы
        String fullName = request.getParameter("fullName");
        String pseudonym = request.getParameter("pseudonym");
        String birthDate = request.getParameter("birthDate");
        String country = request.getParameter("country");
        String album = request.getParameter("album");
        
        // Извлекаем ID альбома из строкового представления
        // Формат: "Album{Id= 1, Title=...}"
        Long idAlbum = null;
        if (album != null && !album.isEmpty() && !album.equals("Выберите альбом")) {
            try {
                int index1 = album.indexOf('=');
                int index2 = album.indexOf(",");
                if (index1 > 0 && index2 > index1) {
                    String idStr = album.substring(index1 + 1, index2).trim();
                    idAlbum = Long.parseLong(idStr);
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        
        // Создаем нового музыканта
        Artist newArtist = new Artist(fullName, pseudonym, birthDate, country, idAlbum, null);
        
        try {
            // Вставляем в базу данных
            Long index = dao.insert(newArtist);
            System.out.println("Adding result: " + index);
        } catch (DAOException e) {
            e.printStackTrace();
        }
        
        // Возвращаемся к отображению списка
        doGet(request, response);
    }
}