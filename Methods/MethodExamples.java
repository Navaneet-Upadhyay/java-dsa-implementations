package Methods;

import java.util.Scanner;

// TOPIC: METHODS, PARAMETERS, ARGUMENTS AND METHOD OVERLOADING
// Tags: #Methods #Parameters #Arguments #Void #MethodOverloading

public class MethodExamples {

    // Void method: prints a message n times.
    public static void print(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(i + ") Hello!");
        }
    }

    // Method overloading: integer arguments.
    public static int sum(int a, int b) {
        return a + b;
    }

    // Method overloading: float arguments.
    public static float sum(float a, float b) {
        return a + b;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a number:");
            int n = sc.nextInt();

            if (n < 0) {
                System.out.println("Number cannot be negative.");
                return;
            }

            print(n);

            // Testing method overloading.
            System.out.println(sum(12, 14));
            System.out.println(sum(25f, 23f));
        }
    }
}
