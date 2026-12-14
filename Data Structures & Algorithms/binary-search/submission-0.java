class Solution {
    public static int search(int[] nums, int target) {
        int lower = 0;
        int higher = nums.length - 1;

        while(lower <= higher){
            int middle = (lower + higher) / 2;

            if(nums[middle] < target){
                lower = middle + 1;
            }else if(nums[middle] > target){
                higher = middle - 1;
            } else{
                return middle;
            }
        }
        
        return -1;
    }
}
