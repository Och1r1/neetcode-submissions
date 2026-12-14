class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxCount = 0;
        HashSet<Character> map = new HashSet<>();
        int leftPointer = 0;

        for(int rightPointer = 0; rightPointer < s.length(); rightPointer++){
            char c = s.charAt(rightPointer);
            while(map.contains(c)){
                map.remove(s.charAt(leftPointer));
                leftPointer++;
            }
            map.add(c);
            maxCount = Math.max(maxCount, rightPointer - leftPointer + 1);
        }

        return maxCount;
    }
}