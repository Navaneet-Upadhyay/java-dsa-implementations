import java.util.*;

// Best time to buy and sell a stock (single transaction).
// arr[i] is the price on day i.
public class StockProfit {
    public static void stocks(int arr[]) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < arr.length; i++) {
            if (buyPrice < arr[i]) {
                // Selling today at arr[i] gives a profit
                int profit = arr[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                // Found a cheaper day to buy
                buyPrice = arr[i];
            }
        }

        System.out.println("Maximum profit: " + maxProfit);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Read the number of days
        int n = sc.nextInt();
        int arr[] = new int[n];

        // Read the price for each day
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        stocks(arr);
        sc.close();
    }
}
