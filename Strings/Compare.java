package Strings;
import java.util.*;
public class Compare {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of words : ");
        int n = sc.nextInt();
        String fruits[]=new String[n];
        System.out.println("Enter your words : ");
        for(int i=0;i<n;i++){
            fruits[i]=sc.next();
        }
        // Display
        for (int i = 0; i < n; i++) {
            System.out.print(fruits[i]+" ");
        }
        System.out.println();

        String largest = fruits[0];
        int l= fruits.length;
        for( int i=1;i<l;i++){
            int val = largest.compareToIgnoreCase(fruits[i]);
                if(val<0){
                    largest = fruits[i];
                }
        }
        System.out.println("Largest alphabetic string is : "+largest);
        sc.close();
    }
}
