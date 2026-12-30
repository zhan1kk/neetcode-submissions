class Solution {
    boolean[][] dp;
    public List<List<String>> partition(String s) {
        int n = s.length();
        dp = new boolean[n][n];

        for (int l = 1; l <= n; l++) {
            for (int i = 0; i <= n - l; i++) {
                dp[i][i + l - 1] = (s.charAt(i) == s.charAt(i + l - 1) && (i + 1 > i + l - 2 || dp[i + 1][i + l - 2]));
            }
        }

        List<List<String>> result = new ArrayList<>();
        List<String> curr = new ArrayList<>();

        dfs(0, s, curr, result);
        return result;
    }

    private void dfs(int i, String s, List<String> curr, List<List<String>> result) {
        if (i >= s.length()) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int j = i; j < s.length(); j++) {
            if (dp[i][j]) {
                curr.add(s.substring(i, j + 1));
                dfs(j + 1, s, curr, result);
                curr.remove(curr.size() - 1);
            }
        }
    }
}
