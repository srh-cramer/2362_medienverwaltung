public class Book extends Media {
    private Author author;
    private String genre;
    private int noOfPages;

    public Book(String title, int year, Author author, String genre, int noOfPages) {
        super(title, year);
        this.author = author;
        this.genre = genre;
        this.noOfPages = noOfPages;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getNoOfPages() {
        return noOfPages;
    }

    public void setNoOfPages(int noOfPages) {
        if (noOfPages <= 0){
            System.err.println("NoOfPages may not be <= 0.");
            return;
        }
        this.noOfPages = noOfPages;
    }

    @Override
    public String toString(){
        return super.toString() + ", Author: " + author
                + ", Genre: " + genre
                + ", Seitenzahl: " + noOfPages;
    }
}
