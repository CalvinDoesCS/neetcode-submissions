class Solution {
    public boolean isAnagram(String s, String t) {
        int[] mapS = new int[26];
        int[] mapT = new int[26];

        for(Character c : s.toCharArray()){
            mapS[c - 'a'] += 1;
        }
        for(Character c : t.toCharArray()){
            mapT[c - 'a'] += 1;
        }
        
        for(int i = 0; i < 26; i++){
            if(mapS[i] != mapT[i]){
                return false;
            }
        }
        return true;
    }
}
