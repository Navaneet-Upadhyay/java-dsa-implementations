import java.util.*;

// Finds the largest element in an array.
public class LargestElement {
    // Returns the maximum element of arr
    public static int large(int arr[]) {
        // Assume the first element is the largest
        int max = arr[0];

        // Compare with the remaining elements
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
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

        System.out.println(large(arr));
        sc.close();
    }
}
