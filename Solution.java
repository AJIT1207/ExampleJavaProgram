import java.util.Arrays;

class Solution {
    public static void main(String[] args) {
        int[] cost = {1, 2, 3, 1};
        System.out.println(minCostClimbingStairs(cost));
    }

    public static int minCostClimbingStairs(int[] cost) {
        if (cost == null || cost.length == 0) {
            return 0;
        }
        if (cost.length == 1) {
            return cost[0];
        }

        int[] dp = Arrays.copyOf(cost, cost.length);
        for (int i = 2; i < dp.length; i++) {
            dp[i] += Math.min(dp[i - 1], dp[i - 2]);
        }

        return Math.min(dp[dp.length - 1], dp[dp.length - 2]);
    }
}
