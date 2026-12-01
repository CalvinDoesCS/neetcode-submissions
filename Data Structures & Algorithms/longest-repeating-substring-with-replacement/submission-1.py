class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        left, right = 0, 0
        freq_map = {}
        maxF = 0
        res = 0
        while right < len(s):
            
            freq_map[s[right]] = freq_map.get(s[right], 0) + 1
            maxF = max(maxF, freq_map[s[right]])

            while (right - left + 1) - maxF > k:

                freq_map[s[left]] -= 1
                left += 1
                
            # New Window Size 
            res = max(res, right - left + 1)

            right += 1
        return res

            

            

