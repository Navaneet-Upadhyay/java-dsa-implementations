
// TOPIC: OPERATORS IN JAVA
// Tags: #Operators #IncrementDecrement #Comparison #Logical #Assignment

public class Operators {
    @SuppressWarnings("unused")
    public static void main(String arg[]) {

        // Increment and decrement operators
        int a = 10;
        int b = ++a; // Pre-increment: increment first, then assign
        int c = a--; // Post-decrement: assign first, then decrement
        int d = a++; // Post-increment: assign first, then increment
        int e = --a; // Pre-decrement: decrement first, then assign

        // Comparison operators: ==, !=, <, >, <=, >=
        System.out.println(b + " " + c + " " + d + " " + e + " " + a + " " +
                (c == d) + " " + (c != d) + " " + (d < e) + " " + (e > a) + " " +
                (b <= c) + " " + (c >= e));

        // Logical AND (&&): both conditions must be true
        System.out.println((3 > 2) && (7 <= 8));

        // Logical AND (&&): both conditions must be true
        System.out.println((3 > 2) && (7 >= 8));

        // Logical OR (||): at least one condition must be true
        System.out.println((3 > 2) || (7 <= 8));

        // Logical OR (||): at least one condition must be true
        System.out.println((3 == 2) || (7 == 8));

        // Logical NOT (!): reverses the boolean result
        System.out.println(!((3 > 2) && (7 <= 8)));

        // Assignment operators: +=, -=, *=, /=, %=
        int A = 10;
        int B = 5;

        System.out.println((A += 17) + " " + (B -= 3) + " " +
                (A *= 4) + " " + (B /= 1) + " " + (A %= 26));
    }
}
