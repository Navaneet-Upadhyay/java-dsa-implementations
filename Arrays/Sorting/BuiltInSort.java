import java.util.*;

// Uses Java's built-in Arrays.sort for ascending and descending order.
public class BuiltInSort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();
        // Integer (not int) is required to use Collections.reverseOrder()
        Integer arr[] = new Integer[n];

        // Read the array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Sort in ascending order
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        // Sort in descending order
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
