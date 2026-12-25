class Solution {
    /*
    [[1,2],[2,3],[3,1],[3,4],[4,5]]	source=1	target=5	

    12 --- 23----\
     \      /    34-----45
        31-------/
    result = 3

    q = []
    front = 4
    level = 3

    visitedRoutes = [0,2,1,3,4]
    visitedStops = [1,2,3,4,5]

    bus stops -> routes
    1 - 0,2
    2 - 0,1
    3 - 1,2,3
    4 - 3,4
    5 - 4
    
    */
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) return 0;
        Map<Integer, Set<Integer>> stopsToRoutes = new HashMap<>();
        for (int i = 0; i < routes.length; i++) {
            int[] route = routes[i];
            for (int r : route) {
                stopsToRoutes.computeIfAbsent(r, k -> new HashSet<>()).add(i);            
            }            
        }    
        if (!stopsToRoutes.containsKey(source) || !stopsToRoutes.containsKey(target))    {
            return -1;
        }
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visitedStops = new HashSet<>();
        Set<Integer> visitedRoutes = new HashSet<>();
        visitedStops.add(source);
        for (int r : stopsToRoutes.get(source)) {
            queue.offer(r);
            visitedRoutes.add(r);
        }
        int level = 0;
        while (!queue.isEmpty()) {
            level++;
            int size = queue.size();
            while (size-- > 0) {
                int frontRoute = queue.poll();
                for (int stop : routes[frontRoute]) {
                    if (stop == target) {
                        return level;
                    }
                    if (visitedStops.contains(stop)) continue;
                    visitedStops.add(stop);
                    for (int r : stopsToRoutes.get(stop)) {
                        if (visitedRoutes.contains(r)) continue;
                        visitedRoutes.add(r);
                        queue.offer(r);                        
                    }
                }
            }
        }
        return -1;
    }
}