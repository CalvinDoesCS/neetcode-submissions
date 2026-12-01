class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        i, j = 0, 1
        maxP = 0
        while j < len(prices):
            
            profit = prices[j] - prices[i]

            maxP = max(maxP, profit)

            if prices[i] > prices[j]:
                i = j

            j += 1
        return maxP