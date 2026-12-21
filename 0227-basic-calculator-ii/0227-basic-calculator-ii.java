class Solution {
    /**        
        a*b + c - d - f*g/h
                           i

        a/p - b*c*d - e*f*g + h
          i

        prev = 0 + a/p - bcd
        curr = -e

        
     */
    public int calculate(String s) {
        int prev = 0, curr = 0;
        int i = 0;
        while (i < s.length() && s.charAt(i) == ' ') i++; // skip spaces
        while (i < s.length() && isNum(s.charAt(i))) {
            curr = curr * 10 + (s.charAt(i) - '0');
            i++;
        }
        while (i < s.length()) {
            char op = ' ';
            while (i < s.length() && s.charAt(i) == ' ') i++; // skip spaces
            if (i < s.length()) op = s.charAt(i++);
            if (op == ' ') break;
            while (i < s.length() && s.charAt(i) == ' ') i++; // skip spaces
            int num = 0;
            while (i < s.length() && isNum(s.charAt(i))) {
                num = num * 10 + (s.charAt(i) - '0');
                i++;
            }
            if (op == '/') {
                curr = curr / num;
            } else if (op == '*') {
                curr = curr * num;
            } else if (op == '+') {
                prev += curr;
                curr = num;
            } else {
                prev += curr;
                curr = -1 * num;
            }
        }
        return prev + curr;
    }

    private boolean isNum(char ch) {
        return '0' <= ch && ch <= '9';
    }
}