import java.io.IOException;
import java.util.Scanner;

public class App {
    static void main() throws IOException {
        System.out.println("yo");

//        userSum();
//        userSubstract();
//        userMultiply();
        userDivide();
    }

    static void userSum() {
        Scanner scanner = new Scanner(System.in);
        int result = 0;

        for (int i = 1; i <= 2; i++) {
            System.out.println("Enter integer " + i + ": ");

            if (scanner.hasNextInt()) {
                result += scanner.nextInt();
            } else {
                System.out.println("You did not enter an integer :(");
                return;
            }
        }

        System.out.println("The sum is " + result + ".");
        scanner.close();
    }

    static void userSubstract() {
        Scanner scanner = new Scanner(System.in);
        int result = 0;

        for (int i = 1; i <= 2; i++) {
            System.out.println("Enter integer " + i + ": ");

            if (scanner.hasNextInt()) {
                if (i == 1) {
                    result = scanner.nextInt();
                } else {
                    result -= scanner.nextInt();
                }
            } else {
                System.out.println("You did not enter an integer :(");
                return;
            }
        }

        System.out.println("The result is " + result + ".");
        scanner.close();
    }

    static void userMultiply() {
        Scanner scanner = new Scanner(System.in);
        int result = 1;

        for (int i = 1; i <= 2; i++) {
            System.out.println("Enter integer " + i + ": ");

            if (scanner.hasNextInt()) {
                result *= scanner.nextInt();
            } else {
                System.out.println("You did not enter an integer :(");
                return;
            }
        }

        System.out.println("The result is " + result + ".");
        scanner.close();
    }

    static void userDivide() {
        Scanner scanner = new Scanner(System.in);
        double result = 1.0;

        for (int i = 1; i <= 2; i++) {
            System.out.println("Enter integer " + i + ": ");

            if (scanner.hasNextInt()) {
                if (i == 1) {
                    result = scanner.nextInt();
                } else {
                    result /= scanner.nextInt();
                }
            } else {
                System.out.println("You did not enter an integer :(");
                return;
            }
        }

        System.out.println("The result is " + result + ".");
        scanner.close();
    }
}
