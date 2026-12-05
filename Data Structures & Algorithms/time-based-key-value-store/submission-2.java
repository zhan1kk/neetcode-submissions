class Pair {
    final int timestamp;
    final String value;

    Pair(int timestamp, String value) {
        this.timestamp = timestamp;
        this.value = value;
    }
}

class TimeMap {
    Map<String, List<Pair>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>())
        .add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        List<Pair> pairList = this.map.get(key);
        if (pairList == null) return "";

        int l = 0;
        int r = pairList.size() - 1;
        int loc = -1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (pairList.get(mid).timestamp <= timestamp) {
                loc = mid;
                l = mid + 1;
            } else {
                r = mid - 1;    
            }
        }
        if (loc == -1) return "";
        Pair ans = pairList.get(loc);
        return ans.value;
    }
}
