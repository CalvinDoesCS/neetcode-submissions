class TimeMap {

    private Map<String, List<Pair<Integer, String>>> keyStore;

    public TimeMap() {
        keyStore = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {

        List<Pair<Integer, String>> list = keyStore.getOrDefault(key, new ArrayList<>());
        list.add(new Pair(timestamp, value));
        keyStore.put(key, list);
    }
    
    public String get(String key, int timestamp) {

        List<Pair<Integer, String>> list = keyStore.getOrDefault(key, new ArrayList<>());
        String result = "";
        //Find the timestamp in the list
        int l = 0;
        int r = list.size() - 1;
        while(l <= r){
            int mid = l + (r-l) / 2;
    
            if(list.get(mid).getKey() <= timestamp){
                result = list.get(mid).getValue();
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }
        return result;
    }

    private static class Pair<K, V> {
        private final K key;
        private final V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }
    }
}
