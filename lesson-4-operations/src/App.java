import java.io.IOException;
import java.util.Scanner;

public class App {
    static void main(String args[]) {
        System.out.println("yo");

        /* Check if the number is even */
        even();

        /* Find average of numbers */
        average(args);

        /* Check if number is in range of 0..<10 */
        checkRange();

        /* Days of the week from user input */
        weekdays();
    }

    static void even() {
        Scanner scanner = new Scanner(System.in);
        int input;

        System.out.println("Please enter an integer:");

        if (scanner.hasNextInt()) {
            input = scanner.nextInt();

            if (input % 2 == 0) {
                System.out.println(input + " is even.");
            } else {
                System.out.println(input + " is odd.");
            }
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }

        scanner.close();
    }

    static void average(String args[]) {
        double sum = 0.0;

        if (args.length == 0) {
            System.out.println("Error - Can't calculate the average - no input arguments provided.");
        } else {
            for (String arg : args) {
                sum += Double.parseDouble(arg);
            }

            double average = sum / args.length;
            System.out.println("The average of arguments is " + average);
        }

    }

    static void checkRange() {
        Scanner scanner = new Scanner(System.in);
        int input;

        System.out.println("Please enter an integer:");

        if (scanner.hasNextInt()) {
            input = scanner.nextInt();

            if (input >= 0 && input < 10) {
                System.out.println(input + " is positive and less than 10 or is 0.");
            } else {
                System.out.println(input + " is negative, or positive and greater than 10.");
            }
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }

        scanner.close();
    }

    static void weekdays() {
        Scanner scanner = new Scanner(System.in);
        int input;

        System.out.println("Please enter an integer:");

        if (scanner.hasNextInt()) {
            input = scanner.nextInt();

            if (input == 1) {
                System.out.println("Day " + input + " is Monday.");
            } else if (input == 2) {
                System.out.println("Day " + input + " is Tuesday.");
            } else if (input == 3) {
                System.out.println("Day " + input + " is Wednesday.");
            } else if (input == 4) {
                System.out.println("Day " + input + " is Thursday.");
            } else if (input == 5) {
                System.out.println("Day " + input + " is Friday.");
            } else if (input == 6) {
                System.out.println("Day " + input + " is Saturday.");
            } else if (input == 7) {
                System.out.println("Day " + input + " is Sunday.");
            } else {
                System.out.println("Day " + input + " is incorrect.");
            }
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }

        scanner.close();
    }
}
