package Bit_Manipulation.Practice;
import java . util.*;
public class Questions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System . in);
        System.out.println("Enter 2 number: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        // Question 1
        System.out.println(x^x);
        System.out.println(Swap(x, y)[0]+" "+Swap(x, y)[1]);
        System.out.println(add1(10));
        upperTolower();
        lowerToupper();
        sc.close();
    }

    // Question 2 
    public static int[] Swap(int a,int b){
        a=a^b;
        b=a^b;
        a=a^b;
        return new int[]{a, b};
    }

    // Question 3
    public static int add1(int n){
        n=-(~n);
        return n;
    }

    // Question 4

    // Uppercase to lowercase: ch | ' '
    public static void upperTolower(){
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            System.out.print((char) (ch | ' ')+" ");
            // prints abcdefghijklmnopqrstuvwxyz
        }
    }

    // Jankari k liye
    // Lowercase to uppercase: ch & '_'
    public static void lowerToupper() {
        for (char ch = 'a'; ch <= 'z'; ch++) {
            System.out.print((char) (ch & '_') + " ");
            
        }
    }
}
