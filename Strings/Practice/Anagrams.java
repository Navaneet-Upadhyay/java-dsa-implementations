package Strings.Practice;

import java.util.*;

public class Anagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two words : ");
        String s1 = sc.next();
        String s2 = sc.next();
        int l = s1.length();
        if(l==s2.length()){
            for (int i = 0; i < l; i++) {
                char ch = s2.charAt(i);
                if (s1.indexOf(ch) != -1) {
                    s1 = s1.replaceFirst(String.valueOf(ch), "");
                }
            }
            if (s1.isEmpty()) {
                System.out.println("Anagram");
            } else {
                System.out.println("Not Anagram");
            }
        }else{
            System.out.println("Not Anagram"); 
        }
        

        sc.close();
    }
}
