class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> output = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, curr, output);

        return output;
    }

    private void backtrack(
        int[] nums,
        boolean[] used,
        List<Integer> curr,
        List<List<Integer>> output
    ) {
        if (curr.size() == nums.length) {
            output.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;

            curr.add(nums[i]);
            used[i] = true;

            backtrack(nums, used, curr, output);

            curr.remove(curr.size() - 1);
            used[i] = false;
        }
    }
}