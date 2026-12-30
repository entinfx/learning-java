package printables;

public class Book implements Printable {
    private String title;

    public Book(String title) {
        this.title = title;
    }

    public static void printBooks(Printable[] printables) {
        for (Printable printable : printables) {
            if (printable instanceof Book book) {
                System.out.println(book.title);
            }
        }
    }

    public void print() {
        System.out.println("Class 'printables.Book' implements interface 'printables.Printable'");
    }
}
