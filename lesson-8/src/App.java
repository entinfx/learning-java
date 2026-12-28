import java.util.Arrays;
import java.util.Objects;

import books.*;

public class App {
    static void main() {
//        /* Flower shop */
//        Flower[] bouquet1 = {
//                new Rose("Netherlands", 3, 14.99),
//                new Tulip("France", 4, 11.99),
//                new Daisy("Poland", 4, 10.99)
//        };
//
//        Flower[] bouquet2 = {
//                new Rose("Netherlands", 3, 14.99),
//                new Daisy("Australia", 3, 16.99),
//                new Daisy("Australia", 3, 16.99)
//        };
//
//        Flower[] bouquet3 = {
//                new Tulip("Portugal", 3, 15.99),
//                new Orchid("France", 4, 11.99),
//                new Daisy("Poland", 4, 10.99)
//        };
//
//        // Cost of bouquet 1
//        double totalCost = 0.0;
//
//        for (Flower flower : bouquet1) {
//            totalCost += flower.getPrice();
//        }
//
//        System.out.println("Cost of bouquet 1: " + totalCost);
//
//        // Cost of bouquet 2
//        totalCost = 0.0;
//
//        for (Flower flower : bouquet2) {
//            totalCost += flower.getPrice();
//        }
//
//        System.out.println("Cost of bouquet 2: " + totalCost);
//
//        // Cost of bouquet 3
//        totalCost = 0.0;
//
//        for (Flower flower : bouquet3) {
//            totalCost += flower.getPrice();
//        }
//
//        System.out.println("Cost of bouquet 3: " + totalCost);
//
//        // Total number of flowers created:
//        System.out.println("Total number of flowers sold: " + Flower.count);

        /* Fruit stand */
//        Fruit[] fruitBasket = {
//                new Apple(150.0, "France", 3.99),
//                new Pear(90.0, "Spain", 2.99),
//                new Apricot(20.0, "Belgium", 1.99)
//        };
//
//        System.out.println("Total cost of all Apples: " + Apple.totalCost);
//        System.out.println("Total cost of all Pears: " + Pear.totalCost);
//        System.out.println("Total cost of all Apricots: " + Apricot.totalCost);
//        System.out.println("Total cost of all Fruit: " + Fruit.totalCost);

        /* Default Object methods (Book class) */
        Book[] books = {
                new Book("Ready Player One", "Ernest Cline", 2011),
                new Book("Ready Player One", "Ernest Cline", 2011),
                new EBook("Nineteen Eighty-Four", "George Orwell", 1949, 46.0),
//                new Book("The Lord of the Rings", "J.R.R. Tolkien", 1954)
        };

//        System.out.println("All books:\n");

//        for (Book book : books) {
//            System.out.println("Book object: " + book);
//            System.out.println("Integer.toHexString(book.hashCode()): " + Integer.toHexString(book.hashCode()));
//        }
//
//        System.out.println("\nbooks[0] == books[1] - " + (books[0] == books[1]));
//        System.out.println("books[0].equals(books[1]) - " + (books[0].equals(books[1])));
//        System.out.println("books[0]: " + books[0] + " books[1]: " + books[1]);
//        System.out.println("Integer.toHexString(books[0].hashCode()): " + Integer.toHexString(books[0].hashCode()));
//        System.out.println("Integer.toHexString(books[1].hashCode()): " + Integer.toHexString(books[1].hashCode()));

        // Both '==' and '.equals()' return 'false' because we haven't provided a way for '.equals()' to compare the
        // Book objects, so it would only return 'true' when both variables point to the same object in memory.

//        Book book3 = books[0];
//
//        System.out.println("\nbooks[0] == book3 - " + (books[0] == book3));
//        System.out.println("books[0].equals(book3) - " + (books[0].equals(book3)));
//        System.out.println("books[0]: " + books[0] + " book3: " + book3);
//        System.out.println("Integer.toHexString(books[0].hashCode()): " + Integer.toHexString(books[0].hashCode()));
//        System.out.println("Integer.toHexString(book3.hashCode()): " + Integer.toHexString(book3.hashCode()));

        // Both '==' and '.equals()' return 'true' because we haven't provided a way for '.equals()' to compare the
        // Book objects, so they both compare by reference and return 'true' because both variables point to the same
        // object in memory.

        /* Overriding 'toString()' and inheritance */
        System.out.println(books); // prints the hash of the Array object
        System.out.println(Arrays.toString(books)); // prints proper conversions to Strings as defined by the overridden
                                                    // toString() method in Book and EBook

        Book book = new Book("The Lord of the Rings", "J.R.R. Tolkien", 1954);

        System.out.println(book);

        book = null;

        System.out.println(book); // prints 'null'
//        System.out.println(book.toString()); // throws exception, can't call methods on 'null'
        System.out.println(String.valueOf(book)); // prints 'null'
        System.out.println(Objects.toString(book, "book not found")); // replaces 'null' with the String
    }
}
