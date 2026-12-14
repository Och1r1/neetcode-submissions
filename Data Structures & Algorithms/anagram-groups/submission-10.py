class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        result = {}
        for i, word in enumerate(strs):
            freq = {chr(j): 0 for j in range(ord('a'), ord('z') + 1)}
            for cha in word:
                freq[cha] += 1

            key = '#'.join(map(str, freq.values()))

            if key not in result:
                result[key] = []

            result[key].append(i)

        final_result = [[] for k in range(len(result))]
        
        for i, item in enumerate(result.values()): # [0,3]
            for it in item:
                final_result[i].append(strs[it])

        return final_result

        
