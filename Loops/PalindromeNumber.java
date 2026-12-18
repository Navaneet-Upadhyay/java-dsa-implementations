package Loops;

import java.util.Scanner;

// TOPIC: CHECK WHETHER A NUMBER IS A PALINDROME
// Tags: #Palindrome #NumberReverse #Methods

public class PalindromeNumber {

    public static long reverse(int n) {

        long rev = 0;

        if (n < 0) {
            return -1;
        }

        while (n != 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }

        return rev;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a number:");
            int n = sc.nextInt();

            long result = reverse(n);

            if (result == -1) {
                System.out.println("Invalid input.");
                return;
            }

            if (n == result) {
                System.out.println(n + " is a palindrome number.");
            } else {
                System.out.println(n + " is not a palindrome number.");
            }
        }
    }
}