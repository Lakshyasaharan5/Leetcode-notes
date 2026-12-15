class Solution {
    /**
          i
        1----5  7---10   15--20
            4-----8 9           22---30
            j

        5-----9
              9----------15

        max(1,5) > min(6,9)   --> no overlap
    
     */
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> resList = new ArrayList<>();
        int i = 0, j = 0;
        while (i < firstList.length && j < secondList.length) {
            int overlapStart = Math.max(firstList[i][0], secondList[j][0]);
            int overlapEnd = Math.min(firstList[i][1], secondList[j][1]);
            if (overlapStart <= overlapEnd) {
                resList.add(new int[]{overlapStart, overlapEnd});
            }
            if (firstList[i][1] < secondList[j][1]) {
                i++;
            } else {
                j++;
            }
        }
        return resList.toArray(new int[0][]);
    }
}