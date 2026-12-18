
import java.util.*;

// Demonstrates Scanner input, data types, type casting and type promotion.

public class TypeConversion {
    public static void main(String arg[]) {

        // Scanner is used to take input from the user.
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number a: ");

        // Different Scanner methods for taking input:
        // sc.nextBoolean() - Boolean input
        // sc.nextByte()    - Byte input
        // sc.nextInt()     - Integer input
        // sc.nextFloat()   - Float input
        // sc.nextLong()    - Long input
        // sc.nextDouble()  - Double input

        long a = sc.nextLong();

        System.out.println("Enter number b: ");
        int b = sc.nextInt();

        // Arithmetic operation with different data types.
        long sum = a + b;
        System.out.println("sum of " + a + " and " + b + " is: " + sum);

        // Assigning int value to long variable (widening conversion).
        a = b;
        System.out.println(a);

        float x = 25.456f;

        // Type casting: converting float to int (narrowing conversion).
        // Decimal part is discarded.
        int y = (int) x;
        System.out.println(y);

        char ch = 'a';
        char che = 'b';

        // Type promotion: char is automatically promoted to int.
        int gum = che;
        int num = ch;

        // During arithmetic operations, char values are promoted to int.
        double d = a + b + x + ch + che;

        // Explicitly casting the final double result to int.
        int e = (int) (a + b + ch + che + d + x);

        System.out.println(num + " " + gum + " " + (che - ch) + " " + d + " " + e);

        byte p = 10;

        // byte operands are promoted to int during multiplication.
        // Explicit casting is required to store the result in byte.
        byte q = (byte) (p * 4);
        System.out.println(q);
        sc.close();
    }
}
