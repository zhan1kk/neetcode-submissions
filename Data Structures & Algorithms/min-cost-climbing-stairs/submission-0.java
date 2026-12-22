class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return count(n, cost, dp);
    }

    private int count(int n, int[] cost, int[] dp) {
        if (n <= 1) return 0;

        if (dp[n] != -1) return dp[n];

        dp[n] = Math.min(
            count(n - 1, cost, dp) + cost[n - 1],
            count(n - 2, cost, dp) + cost[n - 2]
        );

        return dp[n];
    }
}