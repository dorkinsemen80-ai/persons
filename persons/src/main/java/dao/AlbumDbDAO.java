package dao;

import domain.Album;
import java.sql.*;
import java.util.LinkedList;
import java.util.List;

public class AlbumDbDAO implements RepositoryDAO<Album> {
    
    private static final String SELECT_ALL = "SELECT id, title, release_year, track_count FROM albums ORDER BY title ASC";
    private static final String SELECT_BY_ID = "SELECT id, title, release_year, track_count FROM albums WHERE id=?";
    private static final String INSERT = "INSERT INTO albums(title, release_year, track_count) VALUES(?, ?, ?)";
    private static final String UPDATE = "UPDATE albums SET title=?, release_year=?, track_count=? WHERE id=?";
    private static final String DELETE = "DELETE FROM albums WHERE id=?";

    private ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    @Override
    public Long insert(Album album) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            pst.setString(1, album.getTitle());
            pst.setInt(2, album.getReleaseYear());
            pst.setInt(3, album.getTrackCount());
            pst.executeUpdate();
            ResultSet gk = pst.getGeneratedKeys();
            if (gk.next()) return gk.getLong("id");
            return -1L;
        } catch (Exception e) { throw new DAOException(e); }
    }

    @Override
    public void update(Album album) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {
            pst.setString(1, album.getTitle());
            pst.setInt(2, album.getReleaseYear());
            pst.setInt(3, album.getTrackCount());
            pst.setLong(4, album.getId());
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
    public Album findById(Long Id) throws DAOException {
        Album album = null;
        try (Connection con = getConnection()) {
            PreparedStatement pst = con.prepareStatement(SELECT_BY_ID);
            pst.setLong(1, Id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) album = fillAlbum(rs);
            rs.close(); pst.close();
        } catch (Exception e) { throw new DAOException(e); }
        return album;
    }

    @Override
    public List<Album> findAll() throws DAOException {
        List<Album> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) list.add(fillAlbum(rs));
            rs.close();
        } catch (Exception e) { throw new DAOException(e); }
        return list;
    }

    private Album fillAlbum(ResultSet rs) throws SQLException {
        Album album = new Album();
        album.setId(rs.getLong("id"));
        album.setTitle(rs.getString("title"));
        album.setReleaseYear(rs.getInt("release_year"));
        album.setTrackCount(rs.getInt("track_count"));
        return album;
    }
}