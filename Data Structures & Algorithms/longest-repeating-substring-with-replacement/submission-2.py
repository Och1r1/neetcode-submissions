# mistakes i made, trying other complicated approaches. think clearly
# first identify this is sliding window problem by seeing that this is finding longest gap or window
# then find what is the simple criteria that would make it valid as a longest gap
# so available variables are left and right pointer, k, what is the maximum repeated char amount in that
# gap. so we have like right - left + 1 is the actual window length, and we can calculate the maximum repeated char frequency thro hashtable, and by that way, there is one tradeoff(now when i think about it, there are only 26 upper english characters, so our space complexity is still constant time, but if this characters amount increases, we need to think the tradeoff between time complexity and space complexity because our brute force solution uses o(1) space complexity.) 

class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        left = 0
        longest = 0
        count = {}

        for right in range(len(s)):
            if s[right] in count:
                count[s[right]] += 1
            else:
                count[s[right]] = 1

            while right - left + 1 - max(count.values()) > k:
                count[s[left]] -= 1
                left += 1

            longest = max(longest, right - left + 1)

        return longest


