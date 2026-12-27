class Solution {
    private static class Edge {
        int to;
        int weight;
        Edge(int t, int w) {
            this.to = t;
            this.weight = w;
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<Edge>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }
        for (int[] f : flights) {
            graph.get(f[0]).add(new Edge(f[1], f[2]));
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]); // [node, price, remaining stops]
        int[][] dist = new int[n][k + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        for (int i = 0; i <= k; i++) {
            dist[src][i] = 0;
        }
        pq.offer(new int[]{src, 0, k + 1});
        while (!pq.isEmpty()) {
            int[] front = pq.poll();
            int u = front[0], price = front[1], remaining = front[2];            
            if (u == dst) {
                return price;
            }
            if (remaining == 0) {
                continue;
            }
            for (Edge nb : graph.get(u)) {
                int v = nb.to;
                int w = nb.weight;
                if (price + w < dist[v][remaining - 1]) {
                    dist[v][remaining - 1] = price + w;
                    pq.offer(new int[]{v, price + w, remaining - 1});
                }
            }
        }
        return -1;
    }
}