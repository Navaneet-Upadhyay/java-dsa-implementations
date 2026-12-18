import java.util.*;

// Calculates the sum of all elements in an array.
public class ArraySum {
    // Returns the sum of all elements of arr
    public static int sumOfArray(int arr[]) {
        int sum = 0;

        // Add each element to sum
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return sum;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();
        int arr[] = new int[n];

        // Read the array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(sumOfArray(arr));
        sc.close();
    }
}
