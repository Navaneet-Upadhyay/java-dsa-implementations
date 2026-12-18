package Loops;

import java.util.Scanner;

// TOPIC: STORE THE REVERSE OF A NUMBER
// Tags: #WhileLoop #NumberReverse

public class NumberReverseValue {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a number to reverse:");
            int n = sc.nextInt();

            long reverse = 0;

            while (n != 0) {
                int digit = n % 10;
                reverse = reverse * 10 + digit;
                n /= 10;
            }

            System.out.println("Reverse: " + reverse);
        }
    }
}