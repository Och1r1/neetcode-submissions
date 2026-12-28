class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        # 1 2 4 8
        # 10 11 12 13
        # 14 20 30 40

        # target is 4
        left = 0 
        right = len(matrix) - 1
        width = len(matrix[0]) - 1

        while left <= right:
            mid = (left + right) // 2

            if target > matrix[mid][width]:
                left = mid + 1
            elif target < matrix[mid][0]:
                right = mid - 1
            else:
                inner_left = 0
                inner_right = width

                while inner_left <= inner_right:
                    inner_mid = (inner_left + inner_right) // 2

                    if target > matrix[mid][inner_mid]:
                        inner_left = inner_mid + 1
                    elif target < matrix[mid][inner_mid]:
                        inner_right = inner_mid - 1
                    else:
                        return True
                return False
        
        return False