class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        converted_nums = set(nums)
        longest = 0

        for i in range(len(nums)):
            num = nums[i]
            if (num - 1) not in converted_nums:
                tracker = 1
                while (num + 1) in converted_nums:
                    num += 1
                    tracker += 1
                
                longest = max(longest, tracker)


        return longest
