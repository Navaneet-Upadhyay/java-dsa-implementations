package Bit_Manipulation;

public class Operations {

    // Get ith bit
    public static void getithbit(int n, int i) {
        int bitmask = (1 << i);
        if ((n & bitmask) == 0) {
            System.out.println(i + " th bit of " + n + " is 0");
        } else {
            System.out.println(i + " th bit of " + n + " is 1");
        }
    }

    // Set ith bit
    public static int setitbit(int n, int i) {
        int bitmask = (1 << i);
        n = (n | bitmask);
        System.out.println(n);
        return n;
    }

    // Clear ith bit
    public static int clearithbit(int n, int i) {
        int bitmask = ~(1 << i);
        System.out.println(n & bitmask);
        return (n & bitmask);
    }

    // Update ith bit
    public static void update(int n,int i,int newbit){
        // if(newbit==0){
        //     clearithbit(n, i);
        // }else{
        //     setitbit(n, i);
        // }
        n=clearithbit(n, i);; // if u have return value of clear ith bit
        int bitmask=(newbit<<i);
        System.out.println(n | bitmask);

    }

    // Clear last i bits
    public static int clearLast( int n,int i){
        int bitmask = ((~0) << i);
        return (n & bitmask);
    }

    // Clear Range of bits
    public static int clearRang(int n, int i, int j){
        int a = n&(~0<<(j+1));
        int b = n&((1<<i)-1);
        return (a | b);
        }
    public static void main(String[] args) {
        getithbit(121, 3);
        setitbit(10, 2);
        clearithbit(10, 2);
        update(10, 2, 1);
        System.out.println(clearLast(10, 2));
        System.out.println(clearRang(10, 02, 4));
    }
}