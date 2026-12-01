class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        # Create the dict

        seen = {}
        # Loop thru the list
        for index, num in enumerate(nums):
            # Complement 
            complement = target - num
            # Check if complement was seen
            if complement in seen:
                return [seen[complement],index]
            else:
                seen[num] = index

        return 0

