package Bit_Manipulation;

public class Exponential {
    public static long modularExponentiation(long a, long b, long m) {
        long ans = 1;

        while (b > 0) {
            if ((b & 1) != 0) {
                ans = (ans * a) % m;
            }

            a = (a * a) % m;
            b = b >> 1;
        }

        return ans;
    }
    public static void main(String[] args) {
        int num=3;
        int pow = 5;
        int ans = 1;
        while (pow>0){
            if((pow & 1)==1){
                ans=ans*num;
            }
            num=num*num;
            pow=pow>>1;
        }
        System.out.println(ans);
        System.out.println(modularExponentiation(123456789,987654321,1000000007));
    }
}
