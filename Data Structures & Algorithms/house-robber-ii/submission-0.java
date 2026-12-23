class Solution {
    public int rob(int[] nums) {
        return Math.max(nums[0], 
               Math.max(calculate(Arrays.copyOfRange(nums, 1, nums.length)), calculate(Arrays.copyOfRange(nums, 0, nums.length - 1))));
    }

    private int calculate(int[] nums) {
        int rob1 = 0;
        int rob2 = 0;

        for (int n : nums) {
            int newRob = Math.max(n + rob1, rob2);
            rob1 = rob2;
            rob2 = newRob;
        }

        return rob2;
    }
}