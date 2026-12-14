class Solution {
    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        char[] chars = s.toCharArray();

        while(left < right){
            if(!Character.isLetterOrDigit(chars[left])){
                left++;
                continue;
            }
            if(!Character.isLetterOrDigit(chars[right])){
                right--;
                continue;
            }


            if(Character.toLowerCase(chars[left]) == Character.toLowerCase(chars[right])){
                left++;
                right--;
                continue;
            } else{
                return false;
            }
        }
        
        return true;
    }
}
