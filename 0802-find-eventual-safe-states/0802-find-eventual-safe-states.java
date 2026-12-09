class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        /**
                     /------>7
                1 -> 2 -> 6
                \
                 ------>3 <- 4
                        \   /
                          5

                
           2----->3---->4
           1------^
            \----------cycle
                
                dfs(node):
                    if (visited) return false
                    visited.add(node)
                    safe = true
                    for nb in graph(node):
                        if !dfs():
                            safe = false

                    if (safe) safeSet.add(node)
                    return safe
         */
        Set<Integer> safeNodes = new HashSet<>();
        Set<Integer> visited = new HashSet<>();
        for (int i = 0; i < graph.length; i++) {
            dfs(graph, i, safeNodes, visited);
        }

        List<Integer> res = new ArrayList<>(safeNodes);
        res.sort((a, b) -> a - b);
        return res;        
    }

    private boolean dfs(int[][] graph, int node, Set<Integer> safeNodes, Set<Integer> visited) {
        if (safeNodes.contains(node)) return true;
        if (visited.contains(node)) return false;
        visited.add(node);
        boolean safe = true;
        for (int nb : graph[node]) {
            if (!dfs(graph, nb, safeNodes, visited)) {
                safe = false;
            }
        }
        if (safe) safeNodes.add(node);
        return safe;
    }
}