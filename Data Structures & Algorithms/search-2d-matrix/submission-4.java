class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0;
        int right = matrix.length - 1;
        int innerLeft = 0;
        int innerRight = matrix[0].length - 1;

        while(left <= right){
            int mid = (int) Math.floor((left + right) / 2);
            if(matrix[mid][0] <= target && matrix[mid][matrix[0].length - 1] >= target){
                while(innerLeft <= innerRight){
                    int innerMid = (innerLeft + innerRight) / 2;
                    if(matrix[mid][innerMid] == target){
                        return true;
                    }
                    else if(matrix[mid][innerMid] < target){
                        innerLeft = innerMid + 1;
                    } else{
                        innerRight = innerMid - 1;
                    }
                }
                break;
            }
            else if(matrix[mid][0] > target){
                right = mid - 1;
            }else{
                left = mid + 1;
            }

        }
        
        return false;
    }
}
