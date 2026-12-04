class Solution {
    /**
         5

         0 000
         1 001  
         2 010
         3 011
         4 100
         5 101

         5 & 1
         5 >> 1
    
     */
    public int[] countBits(int n) {
        int[] res = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            int ones = 0;
            int curr = i;
            for (int j = 1; j <= 31; j++) {
                if ((curr & 1) == 1) {
                    ones++;
                }
                curr = curr >> 1;
            }
            res[i] = ones;
        }

        return res;
    }
}