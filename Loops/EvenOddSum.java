package Loops;

import java.util.Scanner;

// TOPIC: SUM OF EVEN AND ODD NUMBERS
// Tags: #DoWhileLoop #EvenOdd #Accumulator

public class EvenOddSum {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            int evenSum = 0;
            int oddSum = 0;
            int choice;

            do {
                System.out.println("Enter a number:");
                int n = sc.nextInt();

                if (n % 2 == 0) {
                    evenSum += n;
                } else {
                    oddSum += n;
                }

                System.out.println("Press 1 to continue, any other number to stop:");
                choice = sc.nextInt();

            } while (choice == 1);

            System.out.println("Sum of even numbers: " + evenSum);
            System.out.println("Sum of odd numbers: " + oddSum);
        }
    }
}
