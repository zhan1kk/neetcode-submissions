class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> output = new ArrayList<>();

        Arrays.sort(candidates);
        backtrack(0, 0, target, candidates, curr, output);
        return output;
    }

    private void backtrack(
        int startIndex,
        int sum,
        int target,
        int[] candidates,
        List<Integer> curr,
        List<List<Integer>> output
    ) {
        if (startIndex == candidates.length) return;
        
        for (int i = startIndex; i < candidates.length; i++) {
            if (i > startIndex && candidates[i] == candidates[i - 1]) continue;

            int num = candidates[i];
            sum += num;
            curr.add(num);

            if (sum < target) {
                backtrack(i + 1, sum, target, candidates, curr, output);
            } else {
                if (sum == target) output.add(new ArrayList<>(curr));
                
                curr.remove(curr.size() - 1);
                break;
            }

            sum -= num;
            curr.remove(curr.size() - 1);
        }
    }
}