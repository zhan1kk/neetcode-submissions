class Solution {
    List<List<String>> res = new ArrayList<>();
    List<String> part = new ArrayList<>();
    Map<String, Boolean> isPaliList = new HashMap<>();
    
    public List<List<String>> partition(String s) {
        dfs(0, 0, s);
        return res;
    }

    private void dfs(int j, int i, String s) {
        if (i >= s.length()) {
            if (i == j) {
                res.add(new ArrayList<>(part));
            }
            return;
        }

        String substring = s.substring(j, i + 1);

        if (isPali(substring)) {
            part.add(s.substring(j, i + 1));
            dfs(i + 1, i + 1, s);
            part.remove(part.size() - 1);
        }

        dfs(j, i + 1, s);
    }

    private boolean isPali(String sub) {
        if (isPaliList.containsKey(sub)) return isPaliList.get(sub);

        int l = 0;
        int r = sub.length() - 1;

        while (l < r) {
            if (sub.charAt(l) != sub.charAt(r)) {
                isPaliList.put(sub, false);
                return false;
            }
            l++;
            r--;
        }

        isPaliList.put(sub, true);
        return true;
    }
}
