import java.util.*;

// Counting Sort: works for non-negative integers.
public class CountingSort {
    public static void countingSort(int arr[]) {
        // Nothing to sort in an empty array
        if (arr.length == 0) {
            return;
        }

        // Find the largest element to size the count array
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest + 1];

        // Count occurrences
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // Build sorted array
        int j = 0;

        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();
        int arr[] = new int[n];

        // Read the array elements (non-negative integers only)
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        countingSort(arr);
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
