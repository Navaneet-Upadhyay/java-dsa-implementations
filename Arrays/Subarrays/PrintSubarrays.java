import java.util.*;

// Prints every subarray and reports the count, minimum sum and maximum sum.
public class PrintSubarrays {
    public static void subArray(int arr[]) {
        int count = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        // i = start index of the subarray
        for (int i = 0; i < arr.length; i++) {
            // j = end index of the subarray
            for (int j = i; j < arr.length; j++) {
                int sum = 0;

                // Print elements from i to j and add them up
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                    sum += arr[k];
                }

                System.out.println();
                count++;

                // Track the smallest and largest subarray sums
                min = Math.min(min, sum);
                max = Math.max(max, sum);
            }
        }

        System.out.println("Total subarrays: " + count);
        System.out.println("Minimum sum: " + min);
        System.out.println("Maximum sum: " + max);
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

        subArray(arr);
        sc.close();
    }
}
