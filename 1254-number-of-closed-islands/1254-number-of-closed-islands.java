class Solution {
    /**
    
        1 1 1 1
        1 0 0 0
        1 1 1 1
     */
    public int closedIsland(int[][] grid) {
        int closed = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0 && dfs(grid, i, j)) {
                    closed++;
                }
            }
        }
        return closed;
    }

    private boolean dfs(int[][] grid, int r, int c) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == 1) {
            return true;
        }
        grid[r][c] = 1;
        return dfs(grid, r + 1, c) &
               dfs(grid, r - 1, c) &
               dfs(grid, r, c + 1) &
               dfs(grid, r, c - 1) &
               (r != 0 & r != grid.length - 1) &
               (c != 0 & c != grid[0].length - 1);
    }
}