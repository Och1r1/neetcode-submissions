class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> nums_hm = new HashSet<>();
        for(int i=0; i < nums.length; i++){
            if(nums_hm.contains(nums[i])){
                return true;
            }
            nums_hm.add(nums[i]);
        }
        return false;
    }
}
