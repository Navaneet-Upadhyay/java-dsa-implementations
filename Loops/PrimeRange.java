package Loops;

import java.util.Scanner;

// TOPIC: PRINT PRIME NUMBERS BETWEEN TWO NUMBERS
// Tags: #PrimeNumber #Methods #ForLoop

public class PrimeRange {

    public static boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static int smaller(int a, int b) {
        return Math.min(a, b);
    }

    public static int larger(int a, int b) {
        return Math.max(a, b);
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter two numbers:");
            int a = sc.nextInt();
            int b = sc.nextInt();

            System.out.println("Prime numbers between " + smaller(a, b)
                    + " and " + larger(a, b) + ":");

            for (int i = smaller(a, b); i <= larger(a, b); i++) {
                if (isPrime(i)) {
                    System.out.print(i + " ");
                }
            }

            System.out.println();
        }
    }
}
