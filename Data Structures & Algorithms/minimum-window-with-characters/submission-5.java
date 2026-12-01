class Solution {
    public String minWindow(String s, String t) {
        // Create a map for t
        Map<Character, Integer> mapT = new HashMap<>();

        for(char c : t.toCharArray()){
            mapT.put(c, mapT.getOrDefault(c, 0) + 1);
        }

        // Create Two pointers to track the window
        int i = 0;
        int j = 0;

        int minLen = s.length() + 1;
        int matched = 0;
        int subStrStart = 0;
        while(j < s.length()){
            char c = s.charAt(j);
            if(mapT.containsKey(c)){
                mapT.put(c, mapT.get(c) - 1 );
                if (mapT.get(c) == 0) matched++;
            }
            while(matched == mapT.size()){
                if(minLen > j - i + 1){
                    minLen = j - i + 1;
                    subStrStart = i;
                }
                char deleted = s.charAt(i++);
                if(mapT.containsKey(deleted)){
                    // If statement is there for in case if we have 2 B in the substring 
                    // but we only have 1 so we still have a matched when we remove one
                    if (mapT.get(deleted) == 0) matched--;
                    
                    mapT.put(deleted, mapT.get(deleted) + 1);
                }
            }
            j++;
        }
        return minLen > s.length() ? "" : s.substring(subStrStart, subStrStart + minLen);
    }
}
