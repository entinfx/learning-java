public class App {
    static void main() {
        /* The Printable Interface */
        Printable[] printables = {
                new Book("Nineteen Eighty-Four"),
                new Book("Ready Player One"),
                new Magazine("Vogue"),
                new Magazine("People")
        };

        for (Printable printable : printables) {
            printable.print();
        }

        Magazine.printMagazines(printables);
        Book.printBooks(printables);
    }
}