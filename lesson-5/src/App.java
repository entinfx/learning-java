import java.util.Scanner;

public class App {
    static void main() {
        System.out.println("yo");

        /* Days of the week with switch */
//        weekdays();

        /* Lines with a while loop */
//        whileLoop();

        /* Bulbs with menu */
//        bulbsMenu();

        /* Factorial with a for-loop */
//        factorialFor();

        /* Odd/even numbers with 'continue' */
//        isOddContinue();

        /* Check primality */
//        isNotPrime();

        /* System.exit() */
//        gracefulExit();

        /* Array search with break */
        arraySearchBreak();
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

    static void bulbsMenu() {
        int demoLength = 16;

        int lights = (int)(Math.random() * (double)Integer.MAX_VALUE);
        int lightsRunning = lights << 1;

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nEnter number 1-4 (1 - blink, 2 - check 1st light, 3 - running lights, 4 - print lights).");
            System.out.println("Enter any other number to exit.");

            if (scanner.hasNextInt()) {
                int userInput = scanner.nextInt();

                switch (userInput) {
                    case 1:
                        // Blinking
                        System.out.println("\nLights blinking:");

                        for (int i = 0; i < demoLength; i++) {
                            lights = ~lights;
                            String lightsBlinkBinary = String.format("%32s", Integer.toBinaryString(lights)).replace(' ', '0');
                            System.out.println(lightsBlinkBinary);
                        }

                        break;
                    case 2:
                        // Is the first light on?
                        boolean firstLampOn = (lights & 0b10000000_00000000_00000000_00000000) != 0;
                        System.out.println("Is the first light on? " + (firstLampOn ? "-Yes" : "-No"));
                        break;
                    case 3:
                        // Running
                        System.out.println("\nLights running:");

                        for (int i = 0; i < demoLength; i++) {
                            // Is the first light on?
                            boolean firstLightOn = (lights & 0b10000000_00000000_00000000_00000000) != 0;

                            // Using "firstLightOn" to have them "running" in a loop w/o turning them all into zeros eventually from
                            // shifting in one direction:
                            lights |= firstLightOn ? 0b1 : 0b0;
                            lights <<= 1;

                            String lightsRunningBinary = String.format("%32s", Integer.toBinaryString(lights)).replace(' ', '0');
                            System.out.println(lightsRunningBinary);
                        }

                        break;
                    case 4:
                        // Print current state of lights
                        String lightsBinary = String.format("%32s", Integer.toBinaryString(lights)).replace(' ', '0');
                        System.out.println(lightsBinary);

                        break;
                    default:
                        scanner.close();
                        return;
                }
            } else {
                System.out.println("Error: You didn't enter an integer :(");
                scanner.close();
                return;
            }
        }
    }

    static void factorialFor() {
        int n = (int)(Math.random() * 6.0);
        int factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + n + " is " + factorial);
    }

    static void isOddContinue() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                continue;
            }

            System.out.println(i + " is odd.");
        }
    }

    static void isNotPrime() {
        int n = (int)(Math.random() * 256.0);

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                System.out.println(n + " is not prime (divisible by " + i + ")");
                return;
            }
        }

        System.out.println(n + " is prime!");
    }

    static void gracefulExit() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a positive number: ");

        if (scanner.hasNextInt()) {
            int userInput = scanner.nextInt();

            if (userInput < 0) {
                System.out.println("Error: The number must be positive!");
                System.exit(1);
            } else {
                System.out.println("Square root of " + userInput + " is " + Math.sqrt(userInput));
            }
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }
    }

    static void arraySearchBreak() {
        int[] array = { 14, 1, 9, 5, 2, 12, 18 };
        int target = 30;
        boolean targetFound = false;

        block: {
            for (int i = 0; i < array.length; i++) {
                if (array[i] == target) {
                    System.out.println(target + " has been found at index " + i + ".");
                    targetFound = true;
                    break block;
                }
            }

            System.out.println(target + " has not been not found.");
        }
    }
}
