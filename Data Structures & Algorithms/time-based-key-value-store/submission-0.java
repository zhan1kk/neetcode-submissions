class Pair {
    int timestamp;
    String value;
}

class TimeMap {
    Map<String, List<Pair>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair> pairList = this.map.get(key);
        Pair pair = new Pair();
        pair.timestamp = timestamp;
        pair.value = value;

        if (pairList == null) {
            pairList = new ArrayList<>();
            this.map.put(key, pairList);
        }
        pairList.add(pair);
    }
    
    public String get(String key, int timestamp) {
        List<Pair> pairList = this.map.get(key);
        if (pairList == null) return "";

        int l = 0;
        int r = pairList.size() - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            Pair pair = pairList.get(mid);

            if (pair.timestamp > timestamp) {
                r = mid - 1;
            } else if (pair.timestamp < timestamp) {
                l = mid + 1;
            } else {
                return pair.value;
            }
        }
        if (r < 0) return "";
        Pair ans = pairList.get(r);
        return ans.value;
    }
}
