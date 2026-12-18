import java.util.*;

// Binary search on an array sorted in ascending order.
public class BinarySearch {
    // Returns the index of key, or -1 if not found
    public static int binSearch(int arr[], int key) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            // Avoids integer overflow compared to (start + end) / 2
            int mid = start + (end - start) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                // Key is in the right half
                start = mid + 1;
            } else {
                // Key is in the left half
                end = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();
        int arr[] = new int[n];

        // Read the array elements (must be sorted in ascending order)
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Read the value to search for
        int key = sc.nextInt();

        System.out.println(binSearch(arr, key));
        sc.close();
    }
}
