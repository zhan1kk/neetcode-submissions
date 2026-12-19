class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> output = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(nums);

        backtrack(0, nums, curr, output);
        return output;
    }

    private void backtrack(
        int index,
        int[] nums,
        List<Integer> curr,
        List<List<Integer>> output
    ) {
        if (index == nums.length) {
            output.add(new ArrayList<>(curr));
            return;
        }

        if (curr.isEmpty() || curr.get(curr.size() - 1) != nums[index]) {
            backtrack(index + 1, nums, curr, output);
        }

        curr.add(nums[index]);
        backtrack(index + 1, nums, curr, output);
        curr.remove(curr.size() - 1);
    }
}