import java.util.Arrays;

public class App {
    static void main() {
        System.out.println("yo");

        /* 1D String array */
        String[] stringArray1 = new String[7];
        stringArray1[0] = "Monday";
        stringArray1[1] = "Tuesday";
        stringArray1[2] = "Wednesday";
        stringArray1[3] = "Thursday";
        stringArray1[4] = "Friday";
        stringArray1[5] = "Saturday";
        stringArray1[6] = "Sunday";

        System.out.println("Last day of the week is " + stringArray1[stringArray1.length - 1] + ".");

        /* 1D double array */
        double[] doubleArray1 = new double[4];
        doubleArray1 = new double[]{9.8, 3.14, 6.28, 1.618};

        System.out.println("The first element is " + doubleArray1[0] + ".");

        /* 2d String array */
        String[][] stringArray2 = new String[3][6];
        stringArray2[0] = new String[]{"a1", "a2", "a3", "a4", "a5", "a6"};
        stringArray2[1] = new String[]{"b1", "b2", "b3", "b4", "b5", "b6"};
        stringArray2[2] = new String[]{"c1", "c2", "c3", "c4", "c5", "c6"};

        System.out.println("\nArray with nested for-loops: ");

        for (String[] row : stringArray2) {
            for (String col : row) {
                System.out.printf(col + " ");
            }

            System.out.println();
        }

        System.out.println("\nArray with a single for-loop and Arrays.toString(): ");

        for (String[] row : stringArray2) {
            System.out.println(Arrays.toString(row));
        }

        System.out.println("\nArray with Arrays.deepToString(): ");

        System.out.println(Arrays.deepToString(stringArray2));

        /* 2D char array*/
        char[][] charArray2 = new char[4][2];
        charArray2 = new char[][]{{'a', '1'}, {'b', '1'}, {'c', '1'}, {'d', '1'}};

        System.out.println("\nArray with nested for-loops: ");

        for (char[] row : charArray2) {
            for (char col : row) {
                System.out.printf("%c", col);
            }

            System.out.println();
        }

        /* Max/min values in each row */
        maxMin();

        /* Running light with System.arraycopy() */
        lightsRunning();

        /* Binary search */
        binarySearch();

        /* Copying part of an array with System.arraycopy() */
        arraycopyDemo();
    }

    static void maxMin() {
        int[][] intArray2 = new int[5][8];
        intArray2 = new int[][]{
                {0, 1, 2, 3, 4, 5, 6, 7, 8},
                {10, 11, 12, 13, 14, 15, 16, 17, 18},
                {20, 21, 22, 23, 24, 25, 26, 27, 28},
                {30, 31, 32, 33, 34, 35, 36, 37, 38},
                {40, 41, 42, 43, 44, 45, 46, 47, 48},
        };

        int[][] maxMinData = new int[5][2];

        for (int rowIndex = 0; rowIndex < intArray2.length; rowIndex++) {
            int currentMin = Integer.MAX_VALUE;
            int currentMax = Integer.MIN_VALUE;

            for (int colIndex = 0; colIndex < intArray2[rowIndex].length; colIndex++) {
                int currentElement = intArray2[rowIndex][colIndex];

                if (currentElement <= currentMin) {
                    currentMin = currentElement;
                }

                if (currentElement >= currentMax) {
                    currentMax = currentElement;
                }
            }

            maxMinData[rowIndex][0] = currentMin;
            maxMinData[rowIndex][1] = currentMax;

            System.out.println("Min and Max values in row " + rowIndex + " are: " + Arrays.toString(maxMinData[rowIndex]));
        }
    }

    // FIXME: Could be improved
    static void lightsRunning() {
        int demoLength = 8;
        int lightsLength = 8;

        boolean[] lights = new boolean[lightsLength];

        for (int i = 0; i < lights.length; i++) {
            lights[i] = Math.random() > 0.5;
        }

        System.out.println("\nLights running:");

        for (int i = 0; i < demoLength; i++) {
            System.arraycopy(new boolean[]{false}, 0, lights, i, 1);
            System.out.println(Arrays.toString(lights));
        }
    }

    static void binarySearch() {
        int[] numbers = {11, 61, 45, 3, 13, 91, 1, 38, 40, 88, 19};
        int target = 45;
        int fakeTarget = 100;

        System.out.println("\nArray before sorting:");
        System.out.println(Arrays.toString(numbers));

        Arrays.sort(numbers);

        int position = Arrays.binarySearch(numbers, target);
        int fakePosition = Arrays.binarySearch(numbers, fakeTarget);

        System.out.println("\nFound " + target + " at index " + position + " in array:");
        System.out.println(Arrays.toString(numbers));

        System.out.println("\nFound " + fakeTarget + " at index " + fakePosition + " in array:");
        System.out.println(Arrays.toString(numbers));

        // The position returned is -12, because the array contains 11 numbers, largest one being 91. 100 isn't
        // present in the array but if it was, it would take the last position at index 11.
        // The formula for the index of an alement that doesn't exist is its -insertionIndex - 1,
        // therefore -11 - 1 = -12.
    }

    static void arraycopyDemo() {
        int numbersLength = 10;
        int[] numbers = new int[numbersLength];

        for (int i = 0; i < numbersLength; i++) {
            numbers[i] = i + 1;
        }

        System.out.println("\nNumbers array before System.arraycopy():");
        System.out.println(Arrays.toString(numbers));

        int newNumbersLength = 5;
        int[] newNumbers = new int[newNumbersLength];
        System.arraycopy(numbers, 2, newNumbers, 0, newNumbersLength);

        System.out.println("\nNumbers array after System.arraycopy():");
        System.out.println(Arrays.toString(newNumbers));
    }
}
