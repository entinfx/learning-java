import com.company.vehicles.*;
import com.company.parts.*;
import com.company.occupations.*;

public class App {
    static void main() {
        /* Phone class */
//        Phone phone0 = new Phone("+44 7500 813033", "iPhone 17", 177.0);
//        Phone phone1 = new Phone("+44 5900 615090", "iPhone 16", 175.0);
//        Phone phone2 = new Phone();
//
//        phone0.getNumber();
//        phone0.receiveCall("Alex");
//        phone0.sendMessages("Buy milk please!", "We're out of coffee!", "Call me!");
//
//        phone1.getNumber();
//        phone1.receiveCall("Tony", "+44 7500 813033");
//
//        phone2.getNumber();
//        phone2.receiveCall("Pam", "+44 3412 781220");

        /* Person class */
//        Person person0 = new Person();
//        Person person1 = new Person("Michael Scott", 44);
//
//        person0.move();
//        person0.talk();
//
//        person1.move();
//        person1.talk();

        /* Matrix class */
//        Matrix matrix0 = new Matrix(4, 4);
//        Matrix matrix1 = new Matrix(4, 4);
//
//        System.out.println("Matrix 0:");
//        matrix0.print();
//
//        System.out.println("\nMatrix 1:");
//        matrix1.print();
//
//        System.out.println("\nMatrix 0 multiplied by 'double':");
//        matrix0.multiply(10.0);
//        matrix0.print();
//
//        System.out.println("\nMatrix 0 multiplied by 'Matrix':");
//        matrix0.multiply(matrix1);
//        matrix0.print();

        /* Library readers */
//        LibraryPatron[] libraryPatrons = {
//            new LibraryPatron(),
//            new LibraryPatron("Jim Halpert", "History", "October 20, 1978", "+44 2500 118719", 18),
//            new LibraryPatron("Pam Beesly", "Fantasy", "March 25, 1979", "+44 2500 844309", 19),
//        };
//
//        Book books[] = {
//                new Book("Ready Player One", "Ernest Cline"),
//                new Book("Nineteen Eighty-Four", "George Orwell")
//        };
//
//        for (LibraryPatron patron : libraryPatrons) {
//            patron.checkOut();
//            patron.checkOut(2);
//            patron.checkOut("Ready Player One", "Nineteen Eighty-Four");
//            patron.checkOut(books);
//
//            patron.checkIn();
//            patron.checkIn(2);
//            patron.checkIn("Ready Player One", "Nineteen Eighty-Four");
//            patron.checkIn(books);
//        }

        /* Print number range recursively */
//        printRange(0, 9);
//        printRange(9, 0);

        /* Inheritance: Bachelor and Master */
        Student students[] = {
                new Student("Britta", "Perry", "Psychology", 3.1),
                new Master("Jeff", "Winger", "Law", 3.4)
        };

        System.out.println("Total number of students: " + Student.count);

//        for (Student student : students) {
//            student.withdrawScholarship();
//        }

        /* Car, Engine, Driver classes */
//        Engine priusEngine = new Engine("Toyota", 103);
//        Driver priusDriver = new Driver("Walter White", 51, 33);
//        Car prius = new Car("Toyota", "Compact", 1480.0, priusEngine, priusDriver);
//
//        prius.start();
//        prius.turnLeft();
//        prius.turnRight();
//        prius.stop();
//
//        System.out.println(prius.toString());

        /* Animal classes */
//        Animal[] animals = {
//                new Cat("Whiskers"),
//                new Dog("Boris"),
//                new Bear("Barry")
//        };
//
//        Vet vet = new Vet();
//
//        for (Animal animal : animals) {
//            vet.treatAnimal(animal);
//        }
//
//        for (Animal animal : animals) {
//            animal.makeNoise();
//            animal.eat();
//        }

        /* Shapes classes */
//        Shape[] shapes = {
//                new Circle("Red", 5.0, 0.0, 0.0),
//                new Rectangle("Green", 10.0, 15.0, 0.0, 0.0)
//        };
//
//        for (Shape shape : shapes) {
//            shape.draw();
//        }

        /* Product, Category, Cart, User classes */
//        Product[] consoleProducts = {
//                new Product("Nintendo Switch OLED", 400.0, 10.0),
//                new Product("Sony PlayStation 5 Slim", 499.99, 9.5),
//                new Product("Xbox Series X", 499.99, 7.0)
//        };
//
//        Product[] smartphoneProducts = {
//                new Product("iPhone X", 1149.0, 10.0),
//                new Product("iPhone 11", 999.0, 9.0),
//                new Product("iPhone 17 Pro", 1200.0, 9.5)
//        };
//
//        Product[] gameProducts = {
//                new Product("League of Legends", 0.0, 2.5),
//                new Product("Valorant", 0.0, 8.5),
//                new Product("Red Dead Redemption", 20.0, 9.0)
//        };
//
//        Category[] categories = {
//                new Category("Consoles", consoleProducts),
//                new Category("Smartphones", smartphoneProducts),
//                new Category("Games", gameProducts)
//        };
//
//        Cart cartFelix = new Cart(consoleProducts);
//        Cart cartHayley = new Cart(smartphoneProducts);
//        Cart cartTaylor = new Cart(gameProducts);
//
//        User users[] = {
//                new User("Felix", "ha76ajabn198ymz4", cartFelix),
//                new User("Hayley", "G9uG0ja8fgDKymYy", cartHayley),
//                new User("Taylor", "8HazaUaAN7aBB4J0", cartTaylor)
//        };
//
//        // Product catalog:
//        for (Category category : categories) {
//            category.printProducts();
//        }
//
//        // Users' purchases:
//        for (User user : users) {
//            user.printPurchases();
//        }

        /* Bank Account ('this' keyword) */
//        BankAccount jensenHuangAccount = new BankAccount("Jensen Huang", 76_000_000_000.88);
//        BankAccount samAltmanAccount = new BankAccount("Sam Altman", 105_000_000_000.02);
//
//        System.out.println(jensenHuangAccount.toString());
//        System.out.println(samAltmanAccount.toString());
//
//        System.out.println("The richer of the two is " + jensenHuangAccount.compareWith(samAltmanAccount).toString());
//
//        jensenHuangAccount.deposit(40_000_000_000.0);
//
//        System.out.println(jensenHuangAccount.toString());
//        System.out.println(samAltmanAccount.toString());
//
//        System.out.println("The richer of the two is " + jensenHuangAccount.compareWith(samAltmanAccount).toString());

        /* Passing objects to methods: Counter */
//        Counter counter = new Counter();
//
//        System.out.println("Counter value before incrementing: " + counter.value);
//
//        incrementCounter(counter);
//
//        System.out.println("Counter value after incrementing: " + counter.value);
//
//        // 'counter' reference itself is passed by value, therefore it's copied into the method and cannot be mutated by
//        // the method
//        resetCounter(counter);
//
//        System.out.println("Counter value after resetting: " + counter.value);

        /* Stack, Heap, StackOverflowError */
        // This errors out, because we're adding method calls and the local variable to the stack infinitely w/o a
        // stopping point. The stack has a fixed size and quickly overflows.
        //
//        printCountdownRogue(128);

        // This method is fixed by adding a stopping point - an early return based on a numerical condition.
//        printCountdownTame(128);
//
//        // Create an Array object in the heap filled with 16 default 'null' slots. Store the reference to the array in
//        // the local variable 'points' in the stack of the current method.
//        Point[] points = new Point[16];
//
//        // Create each 'Point' object in the heap and overwrite with their references the empty 'null' slots of the
//        // Array object created earlier in the heap. The 'points' reference still points to the array in heap which in
//        // turn points to each Point object.
//        for (int i = 0; i < points.length; i++) {
//            points[i] = new Point(Math.random() * 128.0, Math.random() * 128.0);
//        }
//
//        for (Point point : points) {
//            System.out.printf("%.2f x %.2f \n", point.getX(), point.getY());
//        }

        /* Vehicle, Bicycle classes ('super' keyword) */
//        Vehicle boat = new Vehicle("Boat");
//        Vehicle regularBicycle = new Bicycle("Regular bicycle", 12);
//        Bicycle mountainBicycle = new Bicycle("Mountain bicycle", 12);
//
//        boat.print();
//        regularBicycle.print();
//        mountainBicycle.print();

        /* The 'final' keyword */
//        MathConstants.Pi += 1.0; // cannot modify constant final value
    }

    static int cannotModifyParam(final int n) {
        // Parameter 'n' is read-only since it's declared as 'final':
        return /* ++ */n;
    }

    static void printCountdownRogue(int n) {
        printCountdownRogue(n - 1);
    }

    static void printCountdownTame(int n) {
        if (n <= 0) return;

        printCountdownTame(n - 1);
    }

    static void incrementCounter(Counter counter) {
        counter.value++;
    }

    static void resetCounter(Counter counter) {
        // 'counter' is a copy of the passed reference. As soon as this method returns, garbage collector will remove
        // the newly created object from memory, and the local copy of the 'counter' reference will get deleted.
        counter = new Counter();
    }

    static int printRange(int rangeStart, int rangeEnd) {
        System.out.println(rangeStart);

        if (rangeStart < rangeEnd) {
            printRange(++rangeStart, rangeEnd);
        } else if (rangeStart > rangeEnd) {
            printRange(--rangeStart, rangeEnd);
        }

        return rangeStart;
    }
}
