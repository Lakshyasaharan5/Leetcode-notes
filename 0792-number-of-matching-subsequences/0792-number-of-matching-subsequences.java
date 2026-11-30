class Solution {
    /**
        s = "abcdec", 
        words = ["a","bb","acdc","ace"]
                              i
                
        a : 0
        b : 1
        c : 2, 5
        d : 3
        e : 4
     */
    public int numMatchingSubseq(String s, String[] words) {
        Map<Integer, List<Integer>> indexMap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            indexMap.put(ch - 'a', new ArrayList<>());
        }
        for (int i = 0; i < s.length(); i++) {
            indexMap.get(s.charAt(i) - 'a').add(i);
        }
        int match = 0;
        for (String w : words) {
            if (match(indexMap, w)) {
                match++;
            }
        }
        return match;
    }

    private boolean match(Map<Integer, List<Integer>> indexMap, String w) {
        int idx = -1;
        for (char ch : w.toCharArray()) { //acdecc
            int key = ch - 'a';
            List<Integer> currList = indexMap.get(key);
            if (currList == null || idx >= currList.get(currList.size() - 1)) {
                return false;
            }
            // linear
            // int k = 0;
            // while (k < currList.size() && currList.get(k) <= idx) {
            //     k++;
            // }
            // binary search   
            int l = 0, r = currList.size() - 1;
            while (l < r) {
                int m = (r - l) / 2 + l;
                if (currList.get(m) <= idx) {
                    l = m + 1;
                } else {
                    r = m;
                }
            }
            idx = currList.get(l);
        }

        return true;
    }
    
}