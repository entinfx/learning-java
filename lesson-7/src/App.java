public class App {
    static void main() {
        /* Phone class */
        Phone phone0 = new Phone("+44 7500 813033", "iPhone 17", 177.0);
        Phone phone1 = new Phone("+44 5900 615090", "iPhone 16", 175.0);
        Phone phone2 = new Phone();

        phone0.getNumber();
        phone0.receiveCall("Alex");
        phone0.sendMessages("Buy milk please!", "We're out of coffee!", "Call me!");

        phone1.getNumber();
        phone1.receiveCall("Tony", "+44 7500 813033");

        phone2.getNumber();
        phone2.receiveCall("Pam", "+44 3412 781220");

        /* Print number range recursively */
//        printRange(0, 9);
//        printRange(9, 0);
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
