package Bit_Manipulation;

public class OddEven {
    public static void OddOrEven(int n){
        if((n & 1) == 0){
            System.out.println("Even Number");
        }else{
            System.out.println("Odd Number");
        }
    }
    public static void main(String[] args) {
        OddOrEven(10);
        OddOrEven(13);
        OddOrEven(15);
        OddOrEven(138);
    }
}
