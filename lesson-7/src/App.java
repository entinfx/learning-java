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
//        Student students[] = {
//                new Student("Britta", "Perry", "Psychology", 3.1),
//                new Master("Jeff", "Winger", "Law", 3.4)
//        };
//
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
        Shape[] shapes = {
                new Circle("Red", 5.0, 0.0, 0.0),
                new Rectangle("Green", 10.0, 15.0, 0.0, 0.0)
        };

        for (Shape shape : shapes) {
            shape.draw();
        }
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
