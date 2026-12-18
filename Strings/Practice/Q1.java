package Strings.Practice;

import java.util.*;

public class Q1 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter a string : ");
      String strg = sc.nextLine();
      int len = strg.length();
      int count =0;
      char ch[]={'a','e','i','o','u'};
      for(int i=0;i<len;i++){
        // if ("aeiou".indexOf(str.charAt(i)) != -1)
        if(Arrays.binarySearch(ch,strg.charAt(i))>0){
            count++;
        }
      }
      System.out.println("There r total "+count+" lower case vowels in \""+strg+"\"");
      sc.close();


    //   Que 2
    String str = "ShradhaDidi";
    String str1 = "ApnaCollege";
    String str2 = "ShradhaDidi";
    System.out.println(str.equals(str1) + " " + str.equals(str2));


    // Que 3
    String stg = "ApnaCollege".replace("l", "");
    System.out.println(stg);
    }

}
