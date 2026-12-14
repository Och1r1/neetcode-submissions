class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        hash_table = {}
        for alpha_s in s:
            if alpha_s in hash_table:
                hash_table[alpha_s] += 1
            else:
                hash_table[alpha_s] = 1


        for alpha_t in t:
            if alpha_t in hash_table and hash_table[alpha_t] > 0:
                hash_table[alpha_t] -= 1
            else:
                return False

        sum = 0
        for ele in hash_table:
            sum += hash_table[ele]

        if sum != 0:
            return False
        else:
            return True

"""
hash_table = {}
for alphabet in s:


#
racecar:
{"r": 2, "a": 2, "c": 2, "e": 1}

and then lets decrease one by one on next round of loop

and by final check, if all elements have 0 value, we will return true, we can just look at their sum is equal to 0 or not.

"""