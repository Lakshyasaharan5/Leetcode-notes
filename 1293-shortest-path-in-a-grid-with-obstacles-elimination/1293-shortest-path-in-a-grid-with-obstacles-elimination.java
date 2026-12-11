class Solution {
    /**
        [0,0,0],       k=2
        [1,1,1],
        [0,1,0]
    
        0 1     k=2
        0 0
    
        0 1     0 0
        0 2     0 0
    
        q = [(11,0)] (i,j,k)
        (10,0)
        dist = [0 ~] 
               [1 2] 
     */
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        int[][][] dist = new int[m][n][k + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int r = 0; r <= k; r++) {
                    dist[i][j][r] = Integer.MAX_VALUE;
                }
            }
        }
        Queue<int[]> q = new LinkedList<>(); // (i, j, k)
        if (grid[0][0] != 1) {
            for (int r = 0; r <= k; r++) {
                dist[0][0][r] = 0;
            }
            q.offer(new int[]{0, 0, k});
        } else {
            q.offer(new int[]{0, 0, k - 1});
        }

        int[][] DIR = {{0,1},{1,0},{-1,0},{0,-1}};
        while (!q.isEmpty()) {
            int[] front = q.poll();
            int r = front[0], c = front[1], remaining = front[2];
            for (int[] d : DIR) {
                int nr = r + d[0], nc = c + d[1];
                if (nr < 0 || nc < 0 || nr >= m || nc >= n || (remaining == 0 && grid[nr][nc] == 1)) {
                    continue;
                }
                int n_remaining = (grid[nr][nc] == 1 ? remaining - 1 : remaining);
                if (dist[nr][nc][n_remaining] > dist[r][c][remaining] + 1) {
                    dist[nr][nc][n_remaining] = dist[r][c][remaining] + 1;
                    q.offer(new int[]{nr, nc, n_remaining});
                }                
            }
        }

        int min = Integer.MAX_VALUE;
        for (int r = 0; r <= k; r++) {
            min = Math.min(min, dist[m - 1][n - 1][r]);
        }
        return (min == Integer.MAX_VALUE ? -1 : min);
    }
}