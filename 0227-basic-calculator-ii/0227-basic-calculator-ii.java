class Solution {
    /**        

        1 - 4 * 2 - 5
                     i
        stack = [1,-8,-5]
        operator = -
        number = 5         
        
        skip spaces
        get the operator        
        skip spaces
        get the number
        based on operator:
            perform operations
        
     */
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();
        int i = 0;

        // skip spaces
        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        // get first number
        // "113"
        // 1*100 + 1*10 + 3*1
        // ((1*1 + 0)*10+1)*10+3
        int num = 0;
        while (i < s.length() && isNum(s.charAt(i))) {
            num = num * 10 + (s.charAt(i) - '0');
            i++;
        }
        st.push(num);

        while (i < s.length()) {
            while (i < s.length() && s.charAt(i) == ' ') {
                i++;
            }
            char op = ' ';
            if (i < s.length()) {
                op = s.charAt(i);
                i++;
            }
            while (i < s.length() && s.charAt(i) == ' ') {
                i++;
            }
            num = 0;
            while (i < s.length() && isNum(s.charAt(i))) {
                num = num * 10 + (s.charAt(i) - '0');
                i++;
            }
            if (op == ' ') break;
            switch (op) {
                case '-':
                    st.push(-1 * num);
                    break;
                case '+':
                    st.push(num);
                    break;
                case '*':
                    st.push(st.pop() * num);
                    break;
                case '/':
                    st.push(st.pop() / num);
                default:
                    break;
            }
        }

        int res = 0;
        Iterator<Integer> it = st.iterator();
        while (it.hasNext()) {
            // System.out.println(it.next());
            res += it.next();
        }
        /**        
        1 - 4 * 2 - 5
            i
        stack = [1,-8,-5]
        operator = -
        number = 5         
        
        skip spaces
        get the operator        
        skip spaces
        get the number
        based on operator:
            perform operations
        
     */
        return res;
    }

    private boolean isNum(char ch) {
        return '0' <= ch && ch <= '9';
    }
}