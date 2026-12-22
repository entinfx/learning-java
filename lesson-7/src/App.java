public class App {
    static void main() {
        /* Print number range recursively */
        printRange(0, 9);
        printRange(9, 0);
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
