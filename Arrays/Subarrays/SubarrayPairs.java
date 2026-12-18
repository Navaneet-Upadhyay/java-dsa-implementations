import java.util.*;

// Prints all pairs (arr[i], arr[j]) with i < j, i.e. every pair of
// elements in the array, as a companion to PrintSubarrays.
public class SubarrayPairs {
    public static void pairs(int arr[]) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.println("(" + arr[i] + ", " + arr[j] + ")");
                count++;
            }
        }

        System.out.println("Total pairs: " + count);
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

        pairs(arr);
        sc.close();
    }
}
