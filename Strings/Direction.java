package Strings;

import java.util.*;

public class Direction {

    public static void displaced(String str){
        int l= str.length();
        int x=0;
        int y=0;
        for (int i=0;i<l;i++){
            char d= str.charAt(i);
            switch (d) {
                case 'N':
                    y+=1;
                    break;
                case 'S':
                    y-=1;
                    break;
                case 'E':
                    x += 1;
                    break;
                case 'W':
                    x -= 1;
                    break;
                default:
                    System.out.println("Invalid direction "+str.charAt(i)+" so we Skipped and continued");
                    continue;
            }
        }
        System.out.println("The total displacement is : "+displacement(x, y));
    }

    public static float displacement(int x , int y){
        double displacement = Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
        return (float)(displacement);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter directions : ");
        String direction = sc.next();
        displaced(direction);
        sc.close();
    }
}
