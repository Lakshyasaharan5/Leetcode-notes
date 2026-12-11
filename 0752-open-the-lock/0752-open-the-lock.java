class Solution {
    /**
        [][][][]

        deadends = [1000] target=2000

        0000 -> 0100 -> 1100 -> 2100 -> 2000

        [][] deadend=[01] target=11

        00 01
        10 11

        0000 -> [9000,1000,0900,0100....]
        
        "0100"    i + 100   (i+1)%10
            i
        
        
     */
    public int openLock(String[] deadends, String target) {
        Set<String> deadendSet = new HashSet<>();
        for (String d : deadends) {
            deadendSet.add(d);
        }
        if (deadendSet.contains("0000")) return -1;
        if (target.equals("0000")) return 0;
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        queue.offer("0000");
        visited.add("0000");
        int dist = 0;
        while (!queue.isEmpty()) {            
            int size = queue.size();
            while (size-- > 0) {
                String front = queue.poll();
                if (front.equals(target)) return dist;
                for (int i = 0; i < 4; i++) {
                    int digit = Integer.parseInt(front.charAt(i) + "");
                    String next = front.substring(0, i) + (digit + 1) % 10 + front.substring(i + 1);
                    String prev = front.substring(0, i) + (digit + 9) % 10 + front.substring(i + 1);
                    if (!deadendSet.contains(next) && !visited.contains(next)) {
                        visited.add(next);
                        queue.offer(next);
                    }
                    if (!deadendSet.contains(prev) && !visited.contains(prev)) {
                        visited.add(prev);
                        queue.offer(prev);
                    }
                }
            }
            dist++;
        }

        return -1;
    }
}