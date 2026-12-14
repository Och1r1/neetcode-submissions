class Solution {
    public boolean isRowValid(char[][] board){
        HashSet<Character> set = new HashSet<>();

        // row
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == '.'){
                    continue;
                }
                if(set.contains(board[i][j])){
                    return false;
                }

                set.add(board[i][j]);
            }
            set.clear();
        }
        return true;
    }

    public boolean isColumnValid(char[][] board){
        HashSet<Character> set = new HashSet<>();

        // row
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[j][i] == '.'){
                    continue;
                }
                if(set.contains(board[j][i])){
                    return false;
                }

                set.add(board[j][i]);
            }
            set.clear();
        }
        return true;
    }

    public boolean isBoxValid(char[][] board){
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                HashSet<Character> set = new HashSet<>();

                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        char current = board[boxRow * 3 + i][boxCol * 3 + j];
                        if (current == '.') continue;
                        if (set.contains(current)) return false;
                        set.add(current);
                    }
                }
            }
        }
        return true;
    }
    
    public boolean isValidSudoku(char[][] board) {
        boolean isRow = isRowValid(board);
        boolean isColumn = isColumnValid(board);
        boolean isBox = isBoxValid(board);

        return isBox && isColumn && isRow;
    }
}
