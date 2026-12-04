class Solution {
    /**
                0 1 2 3 4 5 6 7 8 9
        nums = [2,2,2,1,2,2,1,2,2,2], k = 2
              0 0 0 0 1 1 1 2 2 2 2

            [1,2,1,2,1,2]   k=2
           0 1 1 2 2 3 3
                       i 

            [1,1,1,1,1] k=1
           0 1 2 3 4 5

           a, b, c

           c - b = k
           b = c - k


             eeeeee o eeeee o eee o eeeeee o
                            i
                                           j

                 o o o o
                 i
                     j
            while i < n:
                move i to odd
                    move j until k odd
                        calculate total subarrays
                i = j
     */
    public int numberOfSubarrays(int[] nums, int k) {
        int good = 0;
        Map<Integer, Integer> prefixMap = new HashMap<>();
        prefixMap.put(0, 1);
        int prefixSum = 0;
        for (int n : nums) {
            prefixSum += (n % 2 == 0 ? 0 : 1);
            int lookBack = prefixSum - k;
            if (prefixMap.containsKey(lookBack)) {
                good += prefixMap.get(lookBack);
            }
            prefixMap.put(prefixSum, prefixMap.getOrDefault(prefixSum, 0) + 1);
        }
        return good;
    }
}