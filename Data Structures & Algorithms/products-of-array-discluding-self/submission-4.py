class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        # nums = [1, 2, 4, 6]
        res = [0] * (len(nums))
        # [0, 0, 0, 0]

        prefix = 1
        for i in range(len(nums)): # 0, 1, 2, 3
            res[i] = prefix # 1, 1, 2, 8 
            prefix *= nums[i]
        
        postfix = 1
        for i in range(len(nums) - 1, -1, -1): #3, 2, 1, 0
            res[i] *= postfix # 48, 24, 12, 8
            postfix *= nums[i] # 48, 24, 6, 1  

        return res