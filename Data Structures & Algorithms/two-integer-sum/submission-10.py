class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        hash_table = {}
        for i in range(len(nums)):
            hash_table[target-nums[i]] = i

        for index, num in enumerate(nums):
            if num in hash_table and hash_table[num] != index:
                return [index, hash_table[num]]