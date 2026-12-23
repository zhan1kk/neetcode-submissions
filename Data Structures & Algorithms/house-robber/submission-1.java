class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        
        return calculate(0, nums, dp);
    }

    private int calculate(int n, int[] nums, int[] dp) {
        if (n >= nums.length) return 0;

        if (dp[n] != -1) return dp[n];

        dp[n] = Math.max(nums[n] + calculate(n + 2, nums, dp), calculate(n + 1, nums, dp));

        return dp[n];
    }
}