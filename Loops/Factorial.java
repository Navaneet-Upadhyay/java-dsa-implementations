package Loops;

import java.util.Scanner;

// TOPIC: FACTORIAL USING A LOOP AND METHOD
// Tags: #Factorial #Methods #ForLoop

public class Factorial {

    public static long factorial(int n) {

        if (n < 0) {
            return -1;
        }

        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            int choice;

            do {
                System.out.println("Enter a number:");
                int n = sc.nextInt();

                long result = factorial(n);

                if (result == -1) {
                    System.out.println("Invalid number for factorial.");
                } else {
                    System.out.println("Factorial of " + n + " is " + result);
                }

                System.out.println("Press 1 to continue, any other number to stop:");
                choice = sc.nextInt();

            } while (choice == 1);
        }
    }
}