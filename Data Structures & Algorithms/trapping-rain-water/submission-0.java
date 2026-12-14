class Solution {
    public static int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = height[left];
        int rightMax = height[right];
        int res = 0;

        while(left <= right){
            if(leftMax >= rightMax){
                int a = height[right];
                if(a >= rightMax){
                    rightMax = a;
                } else{
                    res += rightMax - a;
                }
                right--;
            }else{
                int b = height[left];
                if(b >= leftMax){
                    leftMax = b;
                } else{
                    res += leftMax - b;
                }
                left++;
            }
        }
        return res;
    }
}
