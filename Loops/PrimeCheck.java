package Loops;

import java.util.Scanner;

// TOPIC: CHECK WHETHER A NUMBER IS PRIME
// Tags: #PrimeNumber #ForLoop #Methods

public class PrimeCheck {

    public static boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        // Check divisors up to the square root of n.
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a number:");
            int n = sc.nextInt();

            if (isPrime(n)) {
                System.out.println(n + " is a prime number.");
            } else {
                System.out.println(n + " is not a prime number.");
            }
        }
    }
}
