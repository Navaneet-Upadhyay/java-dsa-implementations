package NumberSystems;

import java.util.*;

public class DecimalToBinary {

    // Convert decimal to binary
    public static int DecToBin(int n) {
        int bin = 0;
        int i = 0;

        while (n > 0) {
            int rem = n % 2;
            bin += rem * (int) Math.pow(10, i);
            n = n / 2;
            i++;
        }

        return bin;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a positive number");
        } else {
            System.out.println("Binary: " + DecToBin(n));
        }

        sc.close();
    }
}