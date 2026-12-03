class Solution {
    public int minOperations(int[] nums, int x) {
        /**
            [1,1,4,2,3], x = 5
                   l
                     r
            1 2 6 8 11
                     i
            target = 6
        
            nums = [3,2,20,1,1,3], x = 10
                    l
                               r
            
            target = 20
            3 5 25 26 27 30
                         i
            
            5,6,7,8,9
        
            5 11 18 26 35
                         i
            target = 31
        
            p + s = x            
            target = total - x
         */
        int sum = 0;
        for (int n : nums)
            sum += n;
        if (x == sum) return nums.length;
        int target = sum - x;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int prefixSum = 0;
        int res = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int find = prefixSum - target;
            if (map.containsKey(find)) {
                int left = map.get(find);
                int right = i;
                int operations = 0;
                if (left >= 0) {
                    operations += left + 1;
                }
                operations += nums.length - right - 1;
                res = Math.min(res, operations);
            }
            map.put(prefixSum, i);
        }
        if (res == Integer.MAX_VALUE)
            return -1;
        return res;
    }
}