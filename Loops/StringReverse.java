package Loops;

import java.util.Scanner;

// TOPIC: REVERSE A STRING USING A LOOP
// Tags: #String #WhileLoop

public class StringReverse {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a string to reverse:");
            String str = sc.nextLine();

            int len = str.length();

            while (len != 0) {
                char ch = str.charAt(len - 1);
                len--;

                System.out.print(ch);
            }

            System.out.println();
        }
    }
}
