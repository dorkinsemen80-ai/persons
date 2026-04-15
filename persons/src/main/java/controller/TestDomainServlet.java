package controller;

import domain.Artist;
import domain.Album;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/test-domain")
public class TestDomainServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Создаем объект альбома
        Album album = new Album(1L, "Abbey Road", 1969, 17);
        
        // Создаем объект музыканта
        Artist artist = new Artist(1L, "The Beatles", null, "1960", "UK", 1L, album);
        
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter writer = response.getWriter();
        try {
            writer.println("<!DOCTYPE html>");
            writer.println("<html><head><meta charset='UTF-8'><title>Test Domain</title></head><body>");
            writer.println("<h2>Тест домена данных - Вариант 15</h2>");
            writer.println("<h3>Album:</h3>");
            writer.println("<p>" + album.toString() + "</p>");
            writer.println("<h3>Artist:</h3>");
            writer.println("<p>" + artist.toString() + "</p>");
            writer.println("<h3>Детали:</h3>");
            writer.println("<ul>");
            writer.println("<li>Album ID: " + album.getId() + "</li>");
            writer.println("<li>Album Title: " + album.getTitle() + "</li>");
            writer.println("<li>Release Year: " + album.getReleaseYear() + "</li>");
            writer.println("<li>Track Count: " + album.getTrackCount() + "</li>");
            writer.println("<li>Artist Name: " + artist.getFullName() + "</li>");
            writer.println("<li>Artist Country: " + artist.getCountry() + "</li>");
            writer.println("<li>Artist Album: " + (artist.getAlbum() != null ? artist.getAlbum().getTitle() : "null") + "</li>");
            writer.println("</ul>");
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