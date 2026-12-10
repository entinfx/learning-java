public class App {
    static void main() {
        boolean a = true;
        String b = "b";
        char c = 'c';
        int d = 0b00001010;
        int e = 012;
        int f = 10;
        int g = 0xa;
        float h = 10.0f;
        double i = 10.0;

        var inferredString = "I'm a string!";

        System.out.println("Primitives: " + a + '\n'
                                          + b + '\n'
                                          + c + '\n'
                                          + d + '\n'
                                          + e + '\n'
                                          + f + '\n'
                                          + g + '\n'
                                          + h + '\n'
                                          + i + '\n'
                                          + inferredString);

        /* Casting methods chain */
        // Widening

        byte x = 120;

        double wideningResult = floatToDouble(longToFloat(intToLong(charToInt(byteToChar(x)))));
        System.out.println("Result of widening casting chain: " + wideningResult);

        // Narrowing

        double y = 121.0;

        char narrowingResult = intToChar(longToInt(floatToLong(doubleToFloat(y))));
        System.out.println("Result of narrowing casting chain: " + narrowingResult);
    }

    /* Widening casting methods - explicit casting b/c char is unsigned */
    static char byteToChar(byte source) {
        return (char) source;
    }

    /* Widening casting methods - implicit casting */
    static int charToInt(char source) {
        int result = source;
        return result;
    }

    static long intToLong(int source) {
        long result = source;
        return result;
    }

    static float longToFloat(long source) {
        float result = source;
        return result;
    }

    static double floatToDouble(float source) {
        double result = source;
        return result;
    }

    /* Narrowing casting methods - explicit casting */
    static float doubleToFloat(double source) {
        float result = (float) source;
        return result;
    }

    static long floatToLong(float source) {
        long result = (long) source;
        return result;
    }

    static int longToInt(long source) {
        int result = (int) source;
        return result;
    }

    static char intToChar(int source) {
        char result = (char) source;
        return result;
    }


    /* Type Conversion Table (rows - source, columns - destination) */

    // I - Implicit
    // E - Explicit
    // X - Impossible
    // T - Same type (no conversion required)
    //
    // Ranges: Boolean -> Byte -> Short -> Char* -> Int -> Long -> Float -> Double
    //
    //          Byte Short Char Int Long Float Double Boolean
    // Byte:    T    I     E    I   I    I     I      X
    // Short:   E    T     E    I   I    I     I      X
    // Char:    E    E     T    I   I    I     I      X
    // Int:     E    E     E    T   I    I     I      X
    // Long:    E    E     E    E   T    I     I      X
    // Float:   E    E     E    E   E    T     I      X
    // Double:  E    E     E    E   E    E     T      X
    // Boolean: X    X     X    X   X    X     X      T
}
