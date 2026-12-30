class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        tracker = set()
        left = 0
        maximum_substring_count = 0

        for right in range(len(s)):
            while s[right] in tracker:
                tracker.remove(s[left])
                left += 1

            tracker.add(s[right])
            maximum_substring_count = max(
                maximum_substring_count, right - left + 1
            )

        return maximum_substring_count