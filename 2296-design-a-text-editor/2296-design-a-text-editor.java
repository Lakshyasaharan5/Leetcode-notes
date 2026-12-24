class TextEditor {
    /**
        0 1 2 3 4 5 6 7 8 9 
        l . e . e . t . p . r . a . c . t . i . c . e . 
                      i
    
            *practice*
            i

        stack = [practi]
      dequeue = [ce]
     */

    Stack<Character> st;
    Deque<Character> deque;
    public TextEditor() {
        st = new Stack<>();
        deque = new ArrayDeque<>();
    }
    
    public void addText(String text) {
        for (char ch : text.toCharArray()) {
            st.push(ch);
        }
    }
    
    public int deleteText(int k) {
        int deleted = 0;
        while (k-- > 0 && !st.isEmpty()) {
            st.pop();
            deleted++;
        }
        return deleted;
    }
    
    public String cursorLeft(int k) {
        while (k-- > 0 && !st.isEmpty()) {
            deque.offerFirst(st.pop());            
        }
        return getLeftString();
    }
    
    public String cursorRight(int k) {
        while (k-- > 0 && !deque.isEmpty()) {
            st.push(deque.pollFirst());
        }
        return getLeftString();
    }

    private String getLeftString() {
        Stack<Character> temp = new Stack<>();
        int i = 10;
        while (i-- > 0 && !st.isEmpty()) {
            temp.push(st.pop());
        }
        String res = "";
        while (!temp.isEmpty()) {
            char curr = temp.pop();
            res += curr;
            st.push(curr);            
        }        
        return res;
    }
}

/**
 * Your TextEditor object will be instantiated and called as such:
 * TextEditor obj = new TextEditor();
 * obj.addText(text);
 * int param_2 = obj.deleteText(k);
 * String param_3 = obj.cursorLeft(k);
 * String param_4 = obj.cursorRight(k);
 */