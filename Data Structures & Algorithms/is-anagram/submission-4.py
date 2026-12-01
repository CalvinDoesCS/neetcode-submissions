class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        # Only anagram when both string size are the same.
        if len(s) != len(t):
            return False

        # Put S and T in dict.
        s_dict = {}
        t_dict = {}
        for letter in s:
            s_dict[letter] = s_dict.get(letter,0) + 1
        for letter in t:
            t_dict[letter] = t_dict.get(letter,0) + 1  
            
        # Return True if same dict.
        return s_dict == t_dict