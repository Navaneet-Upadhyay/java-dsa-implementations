import java.util.*;

// Searches for a key in an array one element at a time.
public class LinearSearch {
    // Returns the index of key in arr, or -1 if not found
    public static int search(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }

        return -1;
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

        // Read the value to search for
        int key = sc.nextInt();
        int index = search(arr, key);

        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Found at index " + index);
        }

        sc.close();
    }
}
