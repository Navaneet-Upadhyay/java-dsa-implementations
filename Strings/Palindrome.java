package Strings;

import java.util.*;

public class Palindrome {

    public static boolean isPalindrome(String str) {
        int l = str.length();
        for (int i = 0; i < l / 2; i++) {
            if (str.charAt(i) == str.charAt(l - i - 1)) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Word : ");
        String str = sc.next();
        if (isPalindrome(str)) {
            System.out.println(str + " is a Palindrome string");
        } else {
            System.out.println(str + " is not a Palindrome string");
        }
        sc.close();
    }
}
