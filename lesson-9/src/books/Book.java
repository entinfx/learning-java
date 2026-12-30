package books;

public class Book {
    protected String title;
    protected String author;
    protected int releaseYear;

    public Book(String title, String author, int releaseYear) {
        this.title = title;
        this.author = author;
        this.releaseYear = releaseYear;
    }

    @Override
    public String toString() {
        return this.title + " by " + this.author + ", released in " + this.releaseYear;
    }
}
