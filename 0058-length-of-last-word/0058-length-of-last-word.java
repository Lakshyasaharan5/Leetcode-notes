class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        int r=s.length()-1;        
        int cnt = 0;
        while(r>=0 && s.charAt(r)!=' '){
            cnt++;
            r--;
        }
        return cnt;
    }
}