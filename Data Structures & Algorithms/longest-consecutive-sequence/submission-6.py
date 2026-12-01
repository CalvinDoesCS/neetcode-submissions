class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        
        # Make nums a set to see if there is a value next in the sequence to have 
        # O(1) lookups
        numSet = set(nums)

        longest_s = 0
        # Iterate thru the list finding the first in the sequence
        for num in nums:
            if num-1 not in numSet:
                # Figure out how long the sequence is.
                length = 1
                while (num + length) in numSet:
                    length += 1
                longest_s = max(longest_s, length)
        return longest_s
