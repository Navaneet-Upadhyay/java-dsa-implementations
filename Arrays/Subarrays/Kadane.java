import java.util.*;

// Kadane's algorithm: maximum sum of a contiguous subarray in O(n).
public class Kadane {
    public static int kadane(int arr[]) {
        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            // Either extend the current subarray or start a new one at arr[i]
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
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

        System.out.println("Maximum subarray sum: " + kadane(arr));
        sc.close();
    }
}
