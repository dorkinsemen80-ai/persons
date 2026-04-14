package domain;

/**
 * Класс данных об альбомах
 */
public class Album {

    // Идентификатор альбома пепе
    private Long id;

    // Название альбома
    private String title;

    // Год выхода
    private Integer releaseYear;

    // Количество композиций
    private Integer trackCount;

    public Album() {
    }

    public Album(String title) {
        this.title = title;
    }

    public Album(Long id, String title, Integer releaseYear, Integer trackCount) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.trackCount = trackCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Integer getTrackCount() {
        return trackCount;
    }

    public void setTrackCount(Integer trackCount) {
        this.trackCount = trackCount;
    }

    @Override
    public String toString() {
        return "Album{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", releaseYear=" + releaseYear +
                ", trackCount=" + trackCount +
                '}';
    }
}