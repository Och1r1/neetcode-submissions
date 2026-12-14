class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        Arrays.sort(nums);  // sort the array first

        int counter = 1;  // start with 1 because a single number counts as a streak
        int max = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                // skip duplicates
                continue;
            } else if (nums[i] == nums[i - 1] + 1) {
                // if it's consecutive
                counter++;
            } else {
                // reset streak
                counter = 1;
            }

            // update max streak
            max = Math.max(max, counter);
        }

        return max;
    }
}
