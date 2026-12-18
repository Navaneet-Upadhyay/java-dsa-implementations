package Loops;

import java.util.Scanner;

// TOPIC: BREAK, CONTINUE AND NESTED LOOPS
// Tags: #Break #Continue #NestedLoops

public class LoopControl {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // BREAK: stop when a multiple of 10 is entered.
            while (true) {
                System.out.print("Enter a number: ");
                int n = sc.nextInt();

                if (n % 10 == 0) {
                    break;
                }

                System.out.println(n);
            }

            System.out.println("Number is a multiple of 10.");

            // CONTINUE: skip normal printing for multiples of 10.
            System.out.print("Enter a limit: ");
            int limit = sc.nextInt();

            for (int i = 1; i <= limit; i++) {
                if (i % 10 == 0) {
                    System.out.print("_ ");
                    continue;
                }

                System.out.print(i + " ");
            }
            System.out.println();

            // NESTED LOOP: star triangle.
            for (int i = 1; i <= limit; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }

            // NESTED LOOP: alphabet triangle.
            char ch = 'A';

            for (int i = 1; i <= limit; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(ch);
                    ch++;
                }
                System.out.println();
            }
        }
    }
}