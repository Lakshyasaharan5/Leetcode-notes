class Solution {
    /**
        2----1---->1
        \-----1---->3-----1---->4

        dist = [0 1 0 1 2]
                0 1 2 3 4

        pq = [(4,2)] (node, time so far)
           (3,1) 
     */
    private class Edge {
        int to;
        int weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<Edge>> graph = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            graph.put(i, new ArrayList<>());
        }
        for (int[] t : times) {
            graph.get(t[0]).add(new Edge(t[1], t[2]));
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]); // [node, time so far]
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        pq.offer(new int[]{k, 0});        
        dist[k] = 0;
        while (!pq.isEmpty()) {
            int[] front = pq.poll();
            int u = front[0], time_so_far = front[1];
            for (Edge nb : graph.get(u)) {
                int v = nb.to;
                int w = nb.weight;
                if (time_so_far + w < dist[v]) {
                    dist[v] = time_so_far + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }
        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            maxTime = Math.max(maxTime, dist[i]);
        }
        return maxTime == Integer.MAX_VALUE ? -1 : maxTime;
    }
}