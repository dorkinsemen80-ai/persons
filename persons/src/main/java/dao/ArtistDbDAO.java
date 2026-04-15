package dao;

import domain.Artist;
import domain.Album;
import java.sql.*;
import java.util.LinkedList;
import java.util.List;
import exception.DAOException;

public class ArtistDbDAO implements RepositoryDAO<Artist> {

    private static final String SELECT_ALL = "SELECT id, full_name, pseudonym, birth_date, country, album_id FROM artists ORDER BY full_name ASC";
    private static final String SELECT_BY_ID = "SELECT id, full_name, pseudonym, birth_date, country, album_id FROM artists WHERE id=?";
    private static final String INSERT = "INSERT INTO artists(full_name, pseudonym, birth_date, country, album_id) VALUES(?,?,?,?,?)";
    private static final String UPDATE = "UPDATE artists SET full_name=?, pseudonym=?, birth_date=?, country=?, album_id=? WHERE id=?";
    private static final String DELETE = "DELETE FROM artists WHERE id=?";

    private ConnectionBuilder builder = new DbConnectionBuilder();
    private AlbumDbDAO albumDao = new AlbumDbDAO();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    @Override
    public Long insert(Artist artist) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            
            pst.setString(1, artist.getFullName());
            pst.setString(2, artist.getPseudonym());
            pst.setString(3, artist.getBirthDate());
            pst.setString(4, artist.getCountry());
            
            // Для album_id
            if (artist.getAlbum() != null) {
                pst.setLong(5, artist.getAlbum().getId());
            } else {
                pst.setNull(5, java.sql.Types.BIGINT);
            }
            
            pst.executeUpdate();
            
            try (ResultSet gk = pst.getGeneratedKeys()) {
                if (gk.next()) {
                    return gk.getLong("id");
                }
                return -1L;
            }
        } catch (SQLException e) {
            throw new DAOException(e);
        }
    }
    @Override
    public void update(Artist artist) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {
            pst.setString(1, artist.getFullName());
            pst.setString(2, artist.getPseudonym());
            pst.setString(3, artist.getBirthDate());
            pst.setString(4, artist.getCountry());
            if (artist.getAlbum() != null) pst.setLong(5, artist.getAlbum().getId());
            else pst.setNull(5, Types.BIGINT);
            pst.setLong(6, artist.getId());
            pst.executeUpdate();
        } catch (Exception e) { throw new DAOException(e); }
    }

    @Override
    public void delete(Long Id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(DELETE)) {
            pst.setLong(1, Id);
            pst.executeUpdate();
        } catch (Exception e) { throw new DAOException(e); }
    }

    @Override
    public Artist findById(Long Id) throws DAOException {
        Artist artist = null;
        try (Connection con = getConnection()) {
            PreparedStatement pst = con.prepareStatement(SELECT_BY_ID);
            pst.setLong(1, Id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) artist = fillArtist(rs);
            rs.close(); pst.close();
        } catch (Exception e) { throw new DAOException(e); }
        return artist;
    }

    @Override
    public List<Artist> findAll() throws DAOException {
        List<Artist> list = new LinkedList<>();
        List<Album> albums = albumDao.findAll(); // Загружаем все альбомы для связывания
        
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Artist a = fillArtist(rs);
                // Находим альбом по ID и привязываем к артисту
                for (Album alb : albums) {
                    if (alb.getId().equals(a.getIdAlbum())) {
                        a.setAlbum(alb);
                        break;
                    }
                }
                list.add(a);
            }
            rs.close();
        } catch (Exception e) { throw new DAOException(e); }
        return list;
    }

    private Artist fillArtist(ResultSet rs) throws SQLException {
        Artist artist = new Artist();
        artist.setId(rs.getLong("id"));
        artist.setFullName(rs.getString("full_name"));
        artist.setPseudonym(rs.getString("pseudonym"));
        artist.setBirthDate(rs.getString("birth_date"));
        artist.setCountry(rs.getString("country"));
        artist.setIdAlbum(rs.getLong("album_id"));
        return artist;
    }
}