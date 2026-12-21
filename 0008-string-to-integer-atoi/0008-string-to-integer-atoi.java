class Solution {
    public int myAtoi(String s) {
        System.out.println("max value " + (long)Integer.MAX_VALUE);
        System.out.println("min value " + (long)Integer.MIN_VALUE);
        int n = s.length();
        int i = 0;
        while (i < n && s.charAt(i) == ' ')
            i++;
        if (i == n) return 0;
        boolean isNeg = false;
        if (s.charAt(i) == '-'){
            isNeg = true;
            i++;
        } else if (s.charAt(i) == '+'){
            isNeg = false;
            i++;
        }
        if (i == n) return 0;
        if (!isDigit(s.charAt(i))) return 0;
        while (i < n && s.charAt(i) == '0')
            i++;
        if (i == n) return 0;
        long res = 0;
        while (i < n && isDigit(s.charAt(i))){
            int digit = s.charAt(i) - '0';
            res = res * 10 + digit;
            i++;
            if ((isNeg ? -1 * res : res) < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            if ((isNeg ? -1 * res : res) > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
        }
        if (isNeg) res *= -1;
        if (res < (long)Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        if (res > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)res; 
        /*
            1 << 31
            "  -0045c5"  res = -45
            skip whitespaces
            if first char is non digit
                return 0
            if first char is '-':
                negative
            if first char is '+':
                postive
            if next char is non digit
                return 0
            while (next char is zero)
                next++
            while (next char is non digit or end)
                res += pow(10)
                next++
            

            456
              ^
            (4*10+5)*10 + 6
        */
        
    }

    boolean isDigit(char ch) {
        return "0123456789".indexOf(ch) != -1;
    }
}