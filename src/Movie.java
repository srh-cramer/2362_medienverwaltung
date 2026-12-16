public class Movie extends Media {
    private String director;
    private String genre;
    private String originalLanguage;

    public Movie(String title, int year, String director, String genre, String originalLanguage) {
        super(title, year);
        this.director = director;
        this.genre = genre;
        this.originalLanguage = originalLanguage;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getOriginalLanguage() {
        return originalLanguage;
    }

    public void setOriginalLanguage(String originalLanguage) {
        this.originalLanguage = originalLanguage;
    }

    @Override
    public String toString(){
        return super.toString() + ", Regisseur: " + director
                + ", Genre: " + genre
                + ", Originalsprache: " + originalLanguage;
    }
}
