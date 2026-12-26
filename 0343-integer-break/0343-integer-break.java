class Solution {
    /**
        3
        1 1 1
        1 2
        2 1
                 3
             1,2   2,1
          1,1  2,0   1,0
        1,0

                4
         1,3      2,2,    3,1    
       1,2 2,1   1,1 2,0  1,0
            

     */
    
    int[] dp;

    public int integerBreak(int n) {
        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return dfs(n);
    }

    private int dfs(int n) {
        if (n == 2) return 1;
        if (n == 3) return 2;

        if (dp[n] != -1) return dp[n];

        int max = 1;

        for (int i = 1; i < n; i++) {
            max = Math.max(max,
                Math.max(
                    i * (n - i),
                    i * dfs(n - i)
                )
            );
        }

        return dp[n] = max;
    }
}