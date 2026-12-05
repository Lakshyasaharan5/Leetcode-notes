class Solution {
    /**
        Input: startTime = [1,2,3,3], 
                 endTime = [3,4,5,6], 
                 profit = [50,10,40,70]
        Output: 120
    
        [1,3] [2,4] [3,5] [3,6]
         120    70   70    70                           

        [13]    [24]    [35]    [36]
    [35]  [36]                    

        sort(arr)
        dfs(start):
            best
            for i from start to n:
                if no overlap:
                    best = max(dfs(i))
            return best + curr profit
     
     */
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] jobs = new int[n][3]; //[start, end, profit]
        for (int i = 0; i < n; i++) {
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];
        }
        Arrays.sort(jobs, (a, b) -> a[0] - b[0]); 

        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        dp[n - 1] = jobs[n - 1][2];    
        // 13 24 35 36
        //        i
        for (int i = n - 2; i >= 0; i--) {
            int l = i + 1, r = n - 1;
            while (l < r) {
                int m = (r - l) / 2 + l;
                if (jobs[m][0] >= jobs[i][1]) {
                    r = m;
                } else {
                    l = m + 1;
                }
            }
            dp[i] = Math.max(dp[i + 1], jobs[i][2]);
            if (jobs[l][0] >= jobs[i][1]) {
                dp[i] = Math.max(dp[i], jobs[i][2] + dp[l]);
            } 
        }
        return dp[0];
    }

    // private int dfs(int[][] jobs, int start, int[] dp) {      
    //     if (dp[start] != -1) return dp[start];  
    //     int currMaxProfit = 0;
    //     for (int i = start + 1; i < jobs.length; i++) {
    //         if (jobs[start][1] <= jobs[i][0]) { // 27 35 56 68
    //             currMaxProfit = Math.max(currMaxProfit, dfs(jobs, i, dp));
    //         }                
    //     }
    //     return dp[start] = currMaxProfit + jobs[start][2];
    // }
}