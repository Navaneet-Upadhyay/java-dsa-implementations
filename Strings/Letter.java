package Strings;

public class Letter {
    public static void printLetter(String string) {
        int l = string.length();
        for (int i = 0; i < l; i++)
            System.out.print(string.charAt(i)+" ");
        return;
    }

    public static void main(String[] args) {
        String name = "Navaneet Upadhyay";
        System.out.println(name);
        System.out.println(name.charAt(12)); // to find character at index "n"
        System.out.println("_____________________________");
        printLetter(name);
    }
}
