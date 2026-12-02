/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */
class Solution {
    /**
        NestedInteger:                
            IntClass
            ListClass

        "[123,[456,[789]]]"
                       i
        ne(123,ne(456,ne(789)))
        st = [] 

        [[-1]]
              i
        []
        front = ne(ne(ne(-1)))

        "[12,[[12],-1],-1]"
          i
            
        st = [ne(ne(12),ne(ne(ne(12)),ne(-1)),ne(-1))]
     */
    public NestedInteger deserialize(String s) {
        Stack<NestedInteger> st = new Stack<>();
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == ',') {
                i++;
                continue;
            }
            if (s.charAt(i) == '[') {
                st.push(new NestedInteger());
                i++;
            } else if (s.charAt(i) == ']') {
                NestedInteger top = st.pop();
                if (st.isEmpty()) {
                    return top;
                }
                st.peek().add(top);
                i++;
            } else {
                boolean isNeg = false;
                if (s.charAt(i) == '-') {
                    isNeg = true;
                    i++;
                }
                int j = i;
                while (j < s.length() && isNum(s.charAt(j))) {
                    j++;
                }
                int num = Integer.parseInt(s.substring(i, j));
                if (isNeg) {
                    num *= -1;
                }
                if (st.isEmpty()) {
                    return new NestedInteger(num);
                }
                st.peek().add(new NestedInteger(num));
                if (s.charAt(j) == ',') {
                    i = j + 1;
                } else {
                    i = j;
                }
            } 
        }
        /**
            "[12,[[12],-1],-1]"
                      i
            st = [ne(12),ne(ne(12)),] 
         */
        return st.pop();
    }

    private boolean isNum(char ch) {
        return '0' <= ch && ch <= '9';
    }
}