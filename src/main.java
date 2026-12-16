void main() {

    Author tolkien = new Author("J.R.R. Tolkien", 1892);

    Book book1 = new Book("Der Herr der Ringe", 1954, tolkien, "Fantasy", 750);
    Movie movie1 = new Movie("Prinzessin Mononoke", 1995, "Miyazaki", "Anime", "Japanisch");
    Magazine magazine1 = new Magazine("c.t.", 2026, 576);

    // Das sollte nicht funktionieren:
    book1.setNoOfPages(-17);
    movie1.setTitle("");

    IO.println(book1);
    IO.println(magazine1);
    IO.println(movie1);
}