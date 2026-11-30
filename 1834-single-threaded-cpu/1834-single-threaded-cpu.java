class Task {
    int enqueueTime;
    int processingTime;
    int index;
    Task(int e, int p, int i) {
        this.enqueueTime = e;
        this.processingTime = p;
        this.index = i;
    }
}
class Solution {
    /**
        tasks = [[1,2,0],[1,2,_]   [200,4,1],[200,2,2],    [4,1,3]]  (start time, duration, index)
                                                              i   
        time = 0

        pq = []
        
        if (front != null) time = front[0]
        if (time < task[i].enqueueTime) time = task[i].enqueueTime
        
        pop from pq
        update current time    
        sweep and push to pq                    

        sort based on start time?
        iterate and keep pushing in pq
        take out from pq and process
     */
    public int[] getOrder(int[][] tasks) {        
        List<Task> sortedTasks = new ArrayList<>();
        int index = 0;
        for (int[] t : tasks) {
            sortedTasks.add(new Task(t[0], t[1], index++));
        }
        sortedTasks.sort((a, b) -> a.enqueueTime - b.enqueueTime);
        PriorityQueue<Task> pq = new PriorityQueue<>((a, b) -> {
            if (a.processingTime == b.processingTime) {
                return a.index - b.index;
            }
            return a.processingTime - b.processingTime;
        });

        int[] res = new int[tasks.length];
        int resIndex = 0;

        int currentTime = 0;
        int i = 0;
        while (i < sortedTasks.size()) {
            Task front = null;
            if (!pq.isEmpty()) {
                front = pq.poll();
            }
            if (front != null) {
                res[resIndex++] = front.index;
                currentTime += front.processingTime;
            }
            if (pq.isEmpty() && currentTime < sortedTasks.get(i).enqueueTime) {
                currentTime = sortedTasks.get(i).enqueueTime;
            }
            while (i < sortedTasks.size() && sortedTasks.get(i).enqueueTime <= currentTime) {
                pq.offer(sortedTasks.get(i++));
            }
        }
        while (!pq.isEmpty()) {
            Task front = pq.poll();
            res[resIndex++] = front.index;
        }
        return res;
    }
}