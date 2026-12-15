class Solution {
    /**
        101023
        1     10       101
     0       1  0 102
   1 10 102
023   23   3     
    
     */
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        dfs(s, 0, new ArrayList<>(), res);
        return res;
    }

    private void dfs(String s, int start, List<String> curr, List<String> res) {
        if (start == s.length()) {
            if (curr.size() == 4) {
                // System.out.println(curr);
                res.add(new String(curr.get(0) + "." + curr.get(1) + "." + curr.get(2) + "." + curr.get(3)));
            }
            return;
        }
        if (s.charAt(start) == '0') {
            curr.add(s.substring(start, start + 1));
            dfs(s, start + 1, curr, res);
            curr.remove(curr.size() - 1);
            return;
        }
        for (int i = start; i < Math.min(start + 3, s.length()); i++) {
            if (Integer.parseInt(s.substring(start, i + 1)) > 255) continue;
            curr.add(s.substring(start, i + 1));
            dfs(s, i + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }
}