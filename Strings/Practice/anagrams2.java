package Strings.Practice;

import java.util.Arrays;
import java.util.Scanner;

public class anagrams2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two words : ");
        String s1 = sc.next().toLowerCase();
        String s2 = sc.next().toLowerCase();
        // Conver strings into the array
        char a[]=s1.toCharArray();
        char b[]=s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if(Arrays.equals(a,b)){
            System.out.println("Anagram");
        }else{
            System.out.println("Not anagram");
        }
        
        sc.close();
    }
    }

