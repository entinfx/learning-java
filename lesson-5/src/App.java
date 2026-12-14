import java.util.Scanner;

public class App {
    static void main() {
        System.out.println("yo");

        /* Days of the week with switch */
//        weekdays();

        /* Lines with a while loop */
        whileLoop();
    }

    static void weekdays() {
        Scanner scanner = new Scanner(System.in);
        int input;

        System.out.println("Please enter an integer:");

        if (scanner.hasNextInt()) {
            input = scanner.nextInt();

            switch (input) {
                case 1:
                    System.out.println("Day " + input + " is Monday.");
                    break;
                case 2:
                    System.out.println("Day " + input + " is Tuesday.");
                    break;
                case 3:
                    System.out.println("Day " + input + " is Wednesday.");
                    break;
                case 4:
                    System.out.println("Day " + input + " is Thursday.");
                    break;
                case 5:
                    System.out.println("Day " + input + " is Friday.");
                    break;
                case 6, 7:
                    System.out.println("Day " + input + " is the weekend!");
                    break;
                default:
                    System.out.println("Day " + input + " is invalid!");
            }
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }

        scanner.close();
    }

    static void whileLoop() {
        int counter = 0;

        while (++counter <= 10) {
            System.out.println("Task " + counter);
        }
    }
}
