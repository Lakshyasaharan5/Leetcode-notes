class Solution {
    /**
        (()())()
        01234567
              i
        st = [(-1,8)]      
        
        (()
        012
          i

        st = [(-1,0)(0,0)(1,0)]
        top = 
        prev = 
     */
    public int longestValidParentheses(String s) {
        Stack<int[]> st = new Stack<>();
        st.push(new int[]{-1, 0});
        for (int i = 0; i < s.length(); i++) {            
            if (st.size() > 1 && s.charAt(i) == ')' && s.charAt(st.peek()[0]) == '(') {
                int[] top = st.pop();
                int[] prev = st.peek();
                prev[1] += top[1] + 2;
            } else {
                st.push(new int[]{i, 0});
            }
        }
        int max = 0;
        while (!st.isEmpty()) {
            max = Math.max(max, st.pop()[1]);
        }
        return max;
    }
}