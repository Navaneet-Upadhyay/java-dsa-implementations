package Strings;

import java.util.*;

public class Basics {
    public static void main(String[] args) {
        char arr[] = { 'a', 'b', 'c' };
        String str = "abcd";
        String str2 = new String("abcd");
        String str1 = "abcd"; // bina new k kisi pura same string ko str1 point karega like str
        System.out.println(arr);
        System.out.println(str);
        System.out.println(str2);
        System.out.println(str1);
        // String comparition
        // Case 1
        if (str1 == str2) {
            System.out.println("Equal.");
        } else {
            System.out.println("Not equal.");
        }
        // Case 2
        if (str1 == str) {
            System.out.println("Equal.");
        } else {
            System.out.println("Not equal.");
        }
        // Case 3
        if (str1.equals(str)) {
            System.out.println("Equal.");
        } else {
            System.out.println("Not equal.");
        }

        // Case 4
        if (str1.equals(str2)) {
            System.out.println("Equal.");
        } else {
            System.out.println("Not equal.");
        }


        // Strings are IMMUTABLE
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string : ");

        // String name = sc.next(); // for 1 one word
        String name = sc.nextLine(); // for 1 one line
        System.out.println(name);

        // Length
        System.out.println(name.length());
        sc.close();

        // Concatination
        String fn = "Navaneet";
        String ln = "Uapdhyay";
        String fullname = fn + " " + ln;
        System.out.println(fullname);
        System.out.println(fullname.substring(2,6));
        // str.substring(start index, end index)
    }
}
