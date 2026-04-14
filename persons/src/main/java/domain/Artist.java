package domain;

/**
 * Класс данных о музыкантах
 */
public class Artist {

    // Идентификатор музыканта
    private Long id;

    // ФИО музыканта
    private String fullName;

    // Псевдоним
    private String pseudonym;

    // Дата рождения пепе
    private String birthDate;

    // Страна
    private String country;

    // Внешний ключ - ссылка на сущность Album
    private Long idAlbum;

    // Навигационное свойство - ссылка на альбом
    private Album album;

    public Artist() {
    }

    public Artist(String fullName, String pseudonym, String birthDate, String country, Album album) {
        this.fullName = fullName;
        this.pseudonym = pseudonym;
        this.birthDate = birthDate;
        this.country = country;
        this.album = album;
    }

    public Artist(String fullName, String pseudonym, String birthDate, String country, Long idAlbum, Album album) {
        this.fullName = fullName;
        this.pseudonym = pseudonym;
        this.birthDate = birthDate;
        this.country = country;
        this.album = album;
        this.idAlbum = idAlbum;
    }

    public Artist(Long id, String fullName, String pseudonym, String birthDate, String country, Long idAlbum, Album album) {
        this.id = id;
        this.fullName = fullName;
        this.pseudonym = pseudonym;
        this.birthDate = birthDate;
        this.country = country;
        this.album = album;
        this.idAlbum = idAlbum;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPseudonym() {
        return pseudonym;
    }

    public void setPseudonym(String pseudonym) {
        this.pseudonym = pseudonym;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Long getIdAlbum() {
        return idAlbum;
    }

    public void setIdAlbum(Long idAlbum) {
        this.idAlbum = idAlbum;
    }

    public Album getAlbum() {
        return album;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }

    @Override
    public String toString() {
        return "Artist{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", pseudonym='" + pseudonym + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", country='" + country + '\'' +
                ", album='" + (album != null ? album.getTitle() : "null") + '\'' +
                '}';
    }
}