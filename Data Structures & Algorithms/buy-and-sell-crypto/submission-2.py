class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        left = prices[0]
        benefit = 0

        for right in range(len(prices)):
            if left > prices[right]:
                left = prices[right]
            else:
                benefit = max(benefit, prices[right] - left)
        
        return benefit