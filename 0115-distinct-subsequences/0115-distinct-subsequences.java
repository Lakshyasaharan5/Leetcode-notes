class Solution {
    /**
           s = abbc
                 i
           t = abc  
                j
    
     */
    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()][t.length()];
        for (int i = 0; i < s.length(); i++) {
            Arrays.fill(dp[i], -1);
        }
        return dfs(s, 0, t, 0, dp);
    }

    private int dfs(String s, int i, String t, int j, int[][] dp) {        
        if (j == t.length()) return 1;
        if (i == s.length()) return 0;
        if (dp[i][j] != -1) return dp[i][j];
        int pick = 0;
        if (s.charAt(i) == t.charAt(j)) {
            pick = dfs(s, i + 1, t, j + 1, dp);
        }
        int skip = dfs(s, i + 1, t, j, dp);
        return dp[i][j] = pick + skip;
    }
}