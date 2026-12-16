class Solution {
    /**
        1

        1
         \
          2

          2
        1   3
          
        dfs(n):
            if n == 0:
                return 1
            if n < 3:
                return n
            curr = 0
            for i in range(1, n + 1):
                left = dfs(i - 1)
                right = dfs(n - i)
                curr += left * right
            return curr

          [0 1 2 ~]
           0 1 2 3

     */
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return dfs(n, dp);
    }

    private int dfs(int n, int[] dp) {
        if (n == 0) {
            return 1;
        }
        if (n <= 2) {
            return n;
        }
        if (dp[n] != -1) return dp[n];
        int curr = 0;
        for (int i = 1; i <= n; i++) {
            curr += dfs(i - 1, dp) * dfs(n - i, dp);
        }
        return dp[n] = curr;
    }
}