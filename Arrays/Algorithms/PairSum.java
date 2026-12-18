import java.util.*;

// Prints all pairs (arr[i], arr[j]) with i < j.
public class PairSum {
    public static void pairs(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            // j starts after i so each pair is printed once
            for (int j = i + 1; j < arr.length; j++) {
                System.out.println("(" + arr[i] + ", " + arr[j] + ")");
            }
        }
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
