package Bit_Manipulation.Practice;
public class test {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 7, 9, 2, 4 };

        int total = 0;

        for (int num : arr) {
            total ^= num;
        }

        int setBit = total & -total;

        int a = 0, b = 0;

        for (int num : arr) {
            if ((num & setBit) == 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }

        System.out.println(a + " " + b);
    }
}