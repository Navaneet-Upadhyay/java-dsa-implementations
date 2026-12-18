package Patterns;

import java.util.Scanner;

// TOPIC: PRINT PREFIXES OF A STRING
// Tags: #Strings #NestedLoops #StringMethods

public class StringPrefixTriangle {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a string:");
            String str = sc.nextLine();

            int len = str.length();

            for (int i = 0; i < len; i++) {

                for (int j = 0; j <= i; j++) {
                    System.out.print(str.charAt(j));
                }

                System.out.println();
            }
        }
    }
}