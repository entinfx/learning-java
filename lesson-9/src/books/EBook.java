package books;

public class EBook extends Book {
    private double filesizeMb;

    public EBook(String title, String author, int releaseYear, double filesizeMb) {
        super(title, author, releaseYear);

        this.filesizeMb = filesizeMb;
    }

    @Override
    public String toString() {
        return super.toString() + ", of size " + this.filesizeMb + "MB";
    }

}
