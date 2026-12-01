class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        res = 0
        i, j = 0, 0
        seen = set()
        for c in s:
            while c in seen:
                temp = s[i]
                seen.remove(temp)
                i+=1     
            res = max(res, j - i + 1)
            seen.add(c)
            j+=1

        return res