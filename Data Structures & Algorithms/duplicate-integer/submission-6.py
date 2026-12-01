class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
         
        # Create a set
        seen = set()
        # Go thru elem in list
        for elem in nums:
            # Check if elem in set, then return True 
            if elem in seen: # O(1) time 
                return True
            else:
                # Add to set
                seen.add(elem)
        # If not found any duplicated, then return False
        return False

