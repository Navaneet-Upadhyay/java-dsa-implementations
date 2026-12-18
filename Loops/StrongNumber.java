package Loops;

import java.util.Scanner;

// TOPIC: CHECK A STRONG NUMBER
// Tags: #StrongNumber #Factorial #WhileLoop

public class StrongNumber {

    // Calculate factorial of a digit.
    public static int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    // Add factorials of all digits.
    public static int strongSum(int n) {
        int sum = 0;

        while (n != 0) {
            int digit = n % 10;
            n /= 10;

            sum += factorial(digit);
        }

        return sum;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a number:");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println(n + " is not a strong number.");
            } else if (n == strongSum(n)) {
                System.out.println(n + " is a strong number.");
            } else {
                System.out.println(n + " is not a strong number.");
            }
        }
    }
}