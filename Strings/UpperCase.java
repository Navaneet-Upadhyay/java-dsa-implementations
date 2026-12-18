package Strings;

public class UpperCase {
    public static  void toUpperC(String str){
        StringBuilder sb= new StringBuilder();
        int len=str.length();
        for(int i=0;i<len;i++){
            char ch=str.charAt(i);
            if (i==0||str.charAt(i-1)==' '){
                sb.append(Character.toUpperCase(ch));
            }else{
                sb.append(str.charAt(i));
            }
        }
        System.out.println("Transformed string is : "+sb);
    }
    public static void main(String[] args) {
        String str = "hey i am navaneet upadhyay";
        toUpperC(str);
    }
}
