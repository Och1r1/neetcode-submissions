# after identifying that this problem is sliding window, first determine, this is fixed size or varying size window. 
#- Longest valid: Shrink while invalid, then update max() outside the while loop because the window is now valid.
#- Shortest valid: Shrink while valid, but update min() inside the while loop before shrinking, because removing an element might make the window invalid.
class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        count = {}
        for ch1 in s1:
            count[ch1] = count.get(ch1, 0) + 1

        left = 0
        window = {}

        for right in range(len(s2)):
            # add 
            window[s2[right]] = window.get(s2[right], 0) + 1

            # window check
            if right - left + 1 > len(s1):
                window[s2[left]] -= 1

                if window[s2[left]] == 0:
                    del window[s2[left]]
                
                left += 1
            # check condition
            if count == window:
                return True
        

        return False
                    