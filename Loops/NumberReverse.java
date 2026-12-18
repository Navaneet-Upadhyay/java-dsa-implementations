package Loops;

import java.util.Scanner;

// TOPIC: REVERSE A NUMBER BY PRINTING ITS DIGITS
// Tags: #WhileLoop #NumberReverse

public class NumberReverse {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a whole number:");
            int n = sc.nextInt();

            // Extract and print the last digit repeatedly.
            while (n != 0) {
                int digit = n % 10;
                n = n / 10;

                System.out.print(digit);
            }

            System.out.println();
        }
    }
}
