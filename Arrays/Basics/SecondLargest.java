import java.util.*;

// Finds the second largest distinct element in an array.
public class SecondLargest {
    // Returns the second largest element, or Integer.MIN_VALUE if it does not exist
    public static int secondLarge(int arr[]) {
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                // New largest: the old largest becomes second
                second = max;
                max = arr[i];
            } else if (arr[i] > second && arr[i] != max) {
                // Between second and max (and not a duplicate of max)
                second = arr[i];
            }
        }

        return second;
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

        int ans = secondLarge(arr);

        if (ans == Integer.MIN_VALUE) {
            System.out.println("Second largest does not exist");
        } else {
            System.out.println(ans);
        }

        sc.close();
    }
}
