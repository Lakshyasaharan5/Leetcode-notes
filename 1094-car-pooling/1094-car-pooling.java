class Solution {
    /**
            N
         W      E --->
            S

        0 1 2 3 4 5 6 7                   

        trips = [[2,1,5],[2,5,7],[3,5,6],[1,6,7]], capacity = 5
                                        [(7,2),]
                    
     */
    public boolean carPooling(int[][] trips, int capacity) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);   //[dest, numPassengers]
        int currSize = 0;
        Arrays.sort(trips, (a, b) -> a[1] - b[1]);

        for (int[] trip : trips) {
            int dest = trip[1];
            while (!pq.isEmpty() && pq.peek()[0] <= dest) {
                currSize -= pq.poll()[1];
            }
            if (currSize + trip[0] > capacity) {
                return false;
            }
            currSize += trip[0];
            pq.offer(new int[]{trip[2], trip[0]});
        }

        return true;
    }
}