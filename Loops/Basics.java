package Loops;
import java.util.Scanner;

// TOPIC: WHILE, FOR AND DO-WHILE LOOPS
// Tags: #WhileLoop #ForLoop #DoWhileLoop

public class Basics {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a number for its multiplication table:");
            int n = sc.nextInt();

            // WHILE LOOP: multiplication table.
            int i = 1;
            while (i <= 10) {
                System.out.println(n + " * " + i + " = " + (n * i));
                i++;
            }

            // WHILE LOOP: sum of first n natural numbers.
            int j = 1;
            int sum = 0;

            while (j <= n) {
                sum += j;
                j++;
            }

            System.out.println("Sum of natural numbers: " + sum);

            // FOR LOOP: print Java n times.
            for (i = 1; i <= n; i++) {
                System.out.print("Java  ");
            }
            System.out.println();

            // FOR LOOP: multiplication table.
            for (i = 1; i <= 10; i++) {
                System.out.println(n + " * " + i + " = " + (n * i));
            }

            // DO-WHILE LOOP: multiplication table.
            int k = 1;
            do {
                System.out.println(n + " * " + k + " = " + (n * k));
                k++;
            } while (k <= 10);
        }
    }
}