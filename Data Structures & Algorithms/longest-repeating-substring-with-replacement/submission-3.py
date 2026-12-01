class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        
        # Window Pointers
        left, right = 0,0

        # Max frequency
        max_f = 0

        # freq hash map for each window
        freq_hash = {}

        res = 0

 
        while right < len(s):
            
            freq_hash[s[right]] = freq_hash.get(s[right], 0) + 1
            
            # Update Max Frequency if changed from adding 1 eariler. 
            max_f = max(max_f, freq_hash[s[right]])


            # We know that window size - the most frequent cannot be > k
            # Example. 
            #       AAAABA - A - 5 and B - 1
            #       6 - 5 = 1 represents the other letters combined
            while (right - left + 1) - max_f > k:

                # increase the left window and remove from map

                freq_hash[s[left]] -= 1 # already defined so no need to get
                left += 1
            res = max(res, right-left+1)
            right += 1
        return res 
            

            

