class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        # nums: [1,2,2,3,3]
        count = {}
        freq = [[] for i in range(len(nums) + 1)]

        for num in nums:
            if num in count:
                count[num] += 1
            else:
                count[num] = 1
        # count: 1: 1, 2: 2, 3: 2
        # reverse: table is 1: 1; 2: 2,3 
        for key, value in count.items():
            freq[value].append(key)
        """
        freq: [
                [], # i = 0 
                [1], # i = 1
                [2,3], # i = 2
                [], # i = 3
                [], # i = 4
                [] # i = 5
              ]
        """
        res = []
        for i in range(len(freq) - 1, 0, -1): 
            for j in range(len(freq[i])):
                res.append(freq[i][j])
                if len(res) == k:
                    return res

            







        
        