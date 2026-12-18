package NumberSystems;

import java.util.Scanner;

// TOPIC: BINARY TO DECIMAL CONVERSION
// Tags: #BinaryToDecimal #NumberSystems #WhileLoop

public class BinaryToDecimal {

    public static long calDecimal(String binary) {

        long decimal = 0;

        for (int i = 0; i < binary.length(); i++) {

            char bit = binary.charAt(i);

            // Binary numbers can contain only 0 and 1.
            if (bit != '0' && bit != '1') {
                return -1;
            }

            decimal = decimal * 2 + (bit - '0');
        }

        return decimal;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a binary number:");
            String n = sc.nextLine().trim();

            long result = calDecimal(n);

            if (result == -1 || n.isEmpty()) {
                System.out.println("Invalid binary number.");
            } else {
                System.out.println("Decimal number: " + result);
            }
        }
    }
}