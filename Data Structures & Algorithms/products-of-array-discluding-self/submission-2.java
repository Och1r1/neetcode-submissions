class Solution {
public static int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int product = 1;
        int index = -1;
        int zeroCount = 0; // <-- add this line
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0){
                zeroCount++; // <-- add this line
                index = i;
                continue;
            }
            product *= nums[i];
        }

        if (zeroCount > 1) { // <-- add this block
            Arrays.fill(result, 0);
            return result;
        }

        if(index == -1){
            int counter = 0;
            for(Integer num: nums){
                result[counter++] = product / num;
            }
        }
        else{
            for(int i = 0; i < nums.length; i++){
                if (i != index){
                    result[i] = 0;
                }
                else{
                    result[i] = product;
                }
            }
        }

        return result;
    }

    public static void main(String[] args){
        int[] arr = {0, 0};
        System.out.println(Arrays.toString(productExceptSelf(arr)));
    }
}
