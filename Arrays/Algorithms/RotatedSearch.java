import java.util.*;

// Search in a rotated sorted array (assumes distinct elements).
public class RotatedSearch {
    // Returns the index of key, or -1 if not found
    public static int search(int arr[], int key) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == key) {
                return mid;
            }

            // Left half is sorted
            if (arr[start] <= arr[mid]) {
                if (key >= arr[start] && key < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            // Right half is sorted
            else {
                if (key > arr[mid] && key <= arr[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();
        int arr[] = new int[n];

        // Read the array elements (rotated sorted array, distinct values)
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Read the value to search for
        int key = sc.nextInt();

        System.out.println(search(arr, key));
        sc.close();
    }
}
