class Solution {
    public String minWindow(String s, String t) {
        
        Map<Character, Integer> map = new HashMap<>();

        for(char c : t.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int end = 0;
        int start = 0;
        int minLen = s.length() + 1;
        int matched = 0; 
        int subStr = 0;
        while( end < s.length()){
            char c = s.charAt(end);
            if(map.containsKey(c)){
                map.put(c, map.get(c) - 1);
                if( map.get(c) == 0) matched++;
            }
            while(matched == map.size()){
                if(minLen > end - start + 1){
                    minLen = end - start + 1;
                    subStr = start;
                }
                char deleted = s.charAt(start++);
                if(map.containsKey(deleted)){
                    if (map.get(deleted) == 0) matched--;
                    map.put(deleted, map.get(deleted) + 1);
                }
            }
            end++;
        }
        return minLen > s.length() ? "" : s.substring(subStr, subStr + minLen);
    }
}
