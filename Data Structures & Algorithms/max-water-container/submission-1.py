class Solution:
    def maxArea(self, heights: List[int]) -> int:
        i, j = 0, len(heights) - 1
        maxAmount = 0
        while j > i:

            areaOfWater = min(heights[i],heights[j]) * (j-i)

            maxAmount = max(areaOfWater, maxAmount)

            if heights[j] > heights[i]:
                i += 1
            else:
                j -= 1
        return maxAmount



