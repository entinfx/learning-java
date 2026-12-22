public class App {
    static void main() {
        /* Print number range recursively */
        printRange(0, 9);
        printRange(9, 0);
    }

    static int printRange(int rangeStart, int rangeEnd) {
        if (rangeStart < rangeEnd) {
            System.out.println(rangeStart);
            printRange(++rangeStart, rangeEnd);
        } else if (rangeStart > rangeEnd) {
            System.out.println(rangeStart);
            printRange(--rangeStart, rangeEnd);
        } else {
            System.out.println(rangeStart);
        }

        return rangeStart;
    }
}
