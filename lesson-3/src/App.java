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
    }

    // Type Conversion Table (rows - source, columns - destination)
    //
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
