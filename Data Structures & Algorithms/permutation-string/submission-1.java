class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        HashMap<Character, Integer> s1Map = new HashMap<>();
        HashMap<Character, Integer> s2Map = new HashMap<>();

        // Count frequency of each character in s1 and the first window of s2
        for (int i = 0; i < s1.length(); i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            s1Map.put(c1, s1Map.getOrDefault(c1, 0) + 1);
            s2Map.put(c2, s2Map.getOrDefault(c2, 0) + 1);
        }

        int matches = 0;
        for (char c : s1Map.keySet()) {
            if (s1Map.get(c).equals(s2Map.getOrDefault(c, 0))) {
                matches++;
            }
        }
        //Create Window
        int l = 0;
        for (int r = s1.length(); r < s2.length(); r++) {
            if (matches == s1Map.size()) {
                return true;
            }

            // Add new character to the current window
            char rightChar = s2.charAt(r);
            s2Map.put(rightChar, s2Map.getOrDefault(rightChar, 0) + 1);
            if (s1Map.containsKey(rightChar)) {
                if (s1Map.get(rightChar).equals(s2Map.get(rightChar))) {
                    matches++;
                } else if (s1Map.get(rightChar) + 1 == s2Map.get(rightChar)) {
                    matches--;
                }
            }

            // Remove the character going out of the window
            char leftChar = s2.charAt(l);
            if (s2Map.get(leftChar) == 1) {
                s2Map.remove(leftChar);
            } else {
                s2Map.put(leftChar, s2Map.get(leftChar) - 1);
            }
            if (s1Map.containsKey(leftChar)) {
                if (s1Map.get(leftChar).equals(s2Map.getOrDefault(leftChar, 0))) {
                    matches++;
                } else if (s1Map.get(leftChar) - 1 == s2Map.getOrDefault(leftChar, 0)) {
                    matches--;
                }
            }
            l++;
        }
        return matches == s1Map.size();
    }
}
