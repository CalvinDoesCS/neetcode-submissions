class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:
        maxArea = 0
        stack = [] # (indexToExtendLeft, height)

        for i, h in enumerate(heights):
            farestLeft = i
            while len(stack) > 0 and stack[-1][1] > h:
                index, height = stack.pop()
                maxArea = max(maxArea, height * (i-index))
                farestLeft = index

            stack.append((farestLeft, h))


        while len(stack) > 0:
            index, height = stack.pop()
            maxArea = max(maxArea, height * (len(heights)-index))
        return maxArea

