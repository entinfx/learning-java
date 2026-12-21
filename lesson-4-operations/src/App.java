import java.util.Scanner;

public class App {
    static void main(String args[]) {
        System.out.println("yo");

        /* Check if the number is even */
        even();

        /* Find average of numbers */
//        average(args);

        /* Check if number is in range of 0..<10 */
//        checkRange();

        /* Multiples of 5 */
//        multiplesOf5();

        /* 5 characters with a for-loop */
//        charLoop();

        /* Days of the week from user input */
//        weekdays();

        /* Countdown */
//        countdown();

        /* Discount eligibility */
//        eligibility();

        /* Smallest by absolute value */
//        minimumAbsolute();

        /* Bulbs */
//        bulbs();
    }

    static void even() {
        Scanner scanner = new Scanner(System.in);
        int input;

        System.out.println("Please enter an integer:");

        if (scanner.hasNextInt()) {
            input = scanner.nextInt();

            if ((input & 1) == 0) {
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

    static void multiplesOf5() {
        int i = 0;

        do {
            i += 5;

            if (i % 5 == 0) {
                System.out.println(i);
            }
        } while (i < 100);
    }

    static void charLoop() {
        for (char c = 'h'; c < 'h' + 5; c++) {
            System.out.println(c);
        }
    }

    static void countdown() {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int sum = 0;

        System.out.println("How many numbers are you going to enter?");

        if (scanner.hasNextInt()) {
            count = scanner.nextInt();

            for (int i = 1; i <= count; i++) {
                System.out.println("Enter a number to add: ");

                if (scanner.hasNextInt()) {
                    sum += scanner.nextInt();
                    System.out.println("Steps left: " + (count - i) + " current sum: " + sum);
                } else {
                    System.out.println("Error: You didn't enter an integer :(");
                    scanner.close();
                    return;
                }
            }
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }

        scanner.close();
    }

    static void eligibility() {
        Scanner scanner = new Scanner(System.in);

        int age;
        int purchaseAmount;

        System.out.println("Please enter your age (integer): ");

        if (scanner.hasNext()) {
            age = scanner.nextInt();
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }

        System.out.println("Please enter your purchase amount in USD (integer): ");

        if (scanner.hasNext()) {
            purchaseAmount = scanner.nextInt();
        } else {
            System.out.println("Error: You didn't enter an integer :(");
            scanner.close();
            return;
        }

        boolean eligible = (age >= 65 || age <= 12) && purchaseAmount >= 1000;
        System.out.println("Your age is " + age + " and your purchase amount is $" + purchaseAmount +
                ". You are " + (eligible ? "eligible" : "not eligible") + " for a discount.");

        scanner.close();
    }

    static void minimumAbsolute() {
        Scanner scanner = new Scanner(System.in);

        int userInputCount = 3;
        double[] userInputAbsolute = new double[userInputCount];

        System.out.println("Enter " + userInputCount + " real numbers (press ENTER after each): ");

        for (int i = 0; i < userInputCount; i++) {
            if (scanner.hasNextDouble()) {
                double userInput = scanner.nextDouble();
                userInputAbsolute[i] = userInput < 0 ? -userInput : userInput;
            } else {
                System.out.println("Error: You didn't enter a double :(");
                scanner.close();
                return;
            }
        }

        double minimum = userInputAbsolute[0];

        for (double i : userInputAbsolute) {
            minimum = i < minimum ? i : minimum;
        }

        System.out.println("The minimum absolute value is " + minimum);

        scanner.close();
    }

    static void bulbs() {
        int demoLength = 16;

        int lights = (int)(Math.random() * (double)Integer.MAX_VALUE);
        int lightsRunning = lights << 1;

        // Blinking
        System.out.println("\nLights blinking:");

        for (int i = 0; i < demoLength; i++) {
            lights = ~lights;
            String lightsBlinkBinary = String.format("%32s", Integer.toBinaryString(lights)).replace(' ', '0');
            System.out.println(lightsBlinkBinary);
        }

        // Running
        System.out.println("\nLights running:");

        for (int i = 0; i < demoLength; i++) {
            // Is the first lamp on?
            boolean firstLampOn = (lights & 0b10000000_00000000_00000000_00000000) != 0;

            // Using "firstLampOn" to have them "running" in a loop w/o turning them all into zeros eventually from
            // shifting in one direction:
            lights |= firstLampOn ? 0b1 : 0b0;
            lights <<= 1;

            String lightsRunningBinary = String.format("%32s", Integer.toBinaryString(lights)).replace(' ', '0');
            System.out.println(lightsRunningBinary);
        }
    }

}
