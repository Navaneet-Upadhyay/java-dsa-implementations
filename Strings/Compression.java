package Strings;

public class Compression {
    public static String toCompress(String str){
        StringBuilder sb = new StringBuilder();
        int len = str.length();
        sb.append(str.charAt(0));
        int count = 1;
        for (int i=1;i<len;i++){
            if(str.charAt(i)==str.charAt(i-1)){
                count++;
            }else{
                if(count>1){
                sb.append(count);
                count =1;
                }
                sb.append(str.charAt(i));
            }
        }
        if (count > 1) {
            sb.append(count);
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        String str = "";
        System.out.println(toCompress(str));
    }
}
