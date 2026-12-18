import java.util.*;

// Trapping Rain Water: computes how much water is trapped between bars.
public class TrappedRainwater {
    public static int trappedWater(int height[]) {
        int n = height.length;

        int leftMax[] = new int[n];
        int rightMax[] = new int[n];

        leftMax[0] = height[0];

        // Calculate left maximum
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }

        rightMax[n - 1] = height[n - 1];

        // Calculate right maximum
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i + 1]);
        }

        int trapped = 0;

        // Calculate trapped water
        for (int i = 0; i < n; i++) {
            // Water level is limited by the shorter of the two tallest walls
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            trapped += waterLevel - height[i];
        }

        return trapped;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Read the number of bars
        int n = sc.nextInt();
        int height[] = new int[n];

        // Read the height of each bar
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        // Fewer than 3 bars cannot trap any water
        if (n < 3) {
            System.out.println("Trapped water: 0");
        } else {
            System.out.println("Trapped water: " + trappedWater(height));
        }

        sc.close();
    }
}
