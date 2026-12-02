class Solution {
    /**
        1----->3
        2------^
         \--------->4

        q = []
        front = 
  time  [1 2 5 6]
         1 2 3 4

        time[nb] = max(time[nb], time[front])
        if (indegree[nb] == 0) {
            time[nb] += own time
            push to queue            
        }

     */
    public int minimumTime(int n, int[][] relations, int[] time) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            graph.put(i, new ArrayList<>());
        }        
        int[] indegree = new int[n + 1];
        for (int[] r : relations) {
            graph.get(r[0]).add(r[1]);
            indegree[r[1]]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        int[] courseTotalMonths = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            if (indegree[i] == 0) {
                courseTotalMonths[i] = time[i - 1];
                queue.offer(i);
            }
        }
        
        while (!queue.isEmpty()) {
            int front = queue.poll();
            for (int nb : graph.get(front)) {
                courseTotalMonths[nb] = Math.max(courseTotalMonths[nb], courseTotalMonths[front]);
                indegree[nb]--;
                if (indegree[nb] == 0) {
                    courseTotalMonths[nb] += time[nb - 1];
                    queue.offer(nb);
                }

            }
        }

        int maxTime = 0;
        for (int months : courseTotalMonths) {
            maxTime = Math.max(maxTime, months);
        }

        return maxTime;
    }
}