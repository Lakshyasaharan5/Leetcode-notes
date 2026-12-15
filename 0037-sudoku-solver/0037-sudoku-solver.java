class Solution {
    /**
        1 2 3
        0 0 0
        0 0 0
    
        0 1 2 3 4 5 6 7 8 
              -----
              (i/3) * 3
    
    */
    public void solveSudoku(char[][] board) {
        dfs(board);
    }

    private boolean dfs(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    continue;
                }
                for (int k = 0; k < 9; k++) {
                    board[i][j] = (char) ('1' + k);
                    if (isValid(board, i, j)) {
                        if (dfs(board)) {
                            return true;
                        }
                    }
                }
                board[i][j] = '.';
                return false;
            }
        }

        return true;
    }

    private boolean isValid(char[][] board, int r, int c) {
        int cnt = 0;
        for (int i = (3 * (r / 3)); i < ((3 * (r / 3)) + 3); i++) {
            for (int j = (3 * (c / 3)); j < ((3 * (c / 3)) + 3); j++) {
                if (board[i][j] == board[r][c]) cnt++;
                if (cnt == 2) return false;
            }
        }
        cnt = 0;
        for (int i = 0; i < 9; i++) {
            if (board[i][c] == board[r][c]) cnt++;
            if (cnt == 2) return false;
        }
        cnt = 0;
        for (int i = 0; i < 9; i++) {
            if (board[r][i] == board[r][c]) cnt++;
            if (cnt == 2) return false;
        }
        return true;
    }
}