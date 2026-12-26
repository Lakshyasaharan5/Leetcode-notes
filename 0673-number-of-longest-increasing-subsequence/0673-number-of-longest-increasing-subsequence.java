class Solution {
    /**
            1 3 3 4 

                1
            3      3       4
         4         4


         return [maxLen + 1, maxCount]

            3 1 

            3   1

    
     */
    List<int[]> dp;    
    public int findNumberOfLIS(int[] nums) {
        dp = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            dp.add(null);
        }
        int maxLen = -1, maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            int[] lis = dfs(nums, i);
                if (lis[0] > maxLen) {
                    maxLen = lis[0];
                    maxCount = lis[1];
                } else if (lis[0] == maxLen) {
                    maxCount += lis[1];
                }
        }        
        return maxCount;
    }

    private int[] dfs(int[] nums, int start) {
        if (start == nums.length) return new int[]{0, 1};
        if (dp.get(start) != null) return dp.get(start);
        int maxLen = -1, maxCount = 0;
        for (int i = start + 1; i < nums.length; i++) {
            if (nums[i] > nums[start]) {
                int[] lis = dfs(nums, i);
                if (lis[0] > maxLen) {
                    maxLen = lis[0];
                    maxCount = lis[1];
                } else if (lis[0] == maxLen) {
                    maxCount += lis[1];
                }
            }            
        }
        if (maxLen == -1) {                        
            dp.set(start, new int[]{1, 1});
            return dp.get(start);
        }
        dp.set(start, new int[]{maxLen + 1, maxCount});
        return dp.get(start);
    }
}