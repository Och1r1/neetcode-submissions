class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        tracker = set() # p, w 
        left = 0 # 
        maximum_substring_count = 0 # 2

        for right in range(len(s)):
            if s[right] in tracker: # 
                while s[right] in tracker: # 
                    tracker.remove(s[left]) #
                    left += 1 #
                
            tracker.add(s[right]) # 
            maximum_substring_count = max(maximum_substring_count, right - left + 1) #
        

        return maximum_substring_count
