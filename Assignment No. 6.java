import java.util.*;

public class EarthquakeRelief {

    // 0/1 Knapsack function
    public static int knapsack(int W, int wt[], int val[], int n) {
        int dp[][] = new int[n + 1][W + 1];

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0)
                    dp[i][w] = 0;
                else if (wt[i - 1] <= w)
                    dp[i][w] = Math.max(
                            val[i - 1] + dp[i - 1][w - wt[i - 1]],
                            dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }
        return dp[n][W];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Earthquake Relief Supply Optimization ===");

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] weight = new int[n];
        int[] value = new int[n];
        String[] name = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for item " + (i + 1) + ":");
            System.out.print("Item name: ");
            name[i] = sc.next();
            System.out.print("Weight (kg): ");
            weight[i] = sc.nextInt();
            System.out.print("Utility value (importance): ");
            value[i] = sc.nextInt();
        }

        System.out.print("\nEnter truck capacity (kg): ");
        int W = sc.nextInt();

        int maxUtility = knapsack(W, weight, value, n);
        System.out.println("\nMaximum total utility value: " + maxUtility);

        // Sort items based on utility value (for better recommendation)
        System.out.println("\nRecommended Items (based on importance):");
        for (int i = 0; i < n; i++) {
            if (value[i] >= 50) // threshold for high importance
                System.out.println("- " + name[i] + " (Value: " + value[i] + ")");
        }

        sc.close();
    }
}
