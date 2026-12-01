class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        
        # Sort the array
        nums.sort()

        result = []

        for i, num in enumerate(nums):

            # If done already then skip
            if i > 0 and num == nums[i-1]:
                continue

            # 2 Pointer
            l, r = i + 1, len(nums) - 1

            while l < r:

                threeSum = num + nums[l] + nums[r]

                # Too big move r
                if threeSum > 0:
                    r -= 1
                elif threeSum < 0:
                    l += 1
                else:
                    result.append([num,nums[l],nums[r]])

                    # Move pointer to ensure that all num combinations are found
                    # Only need to move left pointer because the right will move 
                    # if it wrong. Also, ensure that if the next left is the same, then 
                    # there's no point in calculate again
     
                    l += 1
                    r -= 1
                    while nums[l] == nums[l-1] and l < r:
                        l += 1
        return result


