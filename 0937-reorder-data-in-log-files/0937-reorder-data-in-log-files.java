class Solution {
    /**
    
        logs = ["a1 9 2 3 1",
                "g1 act car",
                "zo4 4 7",
                "ab1 off key dog",
                "a8 act zoo"]

     */
    public String[] reorderLogFiles(String[] logs) {
        List<String> resList = new ArrayList<>();
        for (String log : logs) {
            if (isAlpha(log.charAt(log.indexOf(" ") + 1))) {
                resList.add(log);
            } 
        }
        resList.sort((a, b) -> {
            String ida = a.substring(0, a.indexOf(" "));
            String idb = b.substring(0, b.indexOf(" "));
            String contenta = a.substring(a.indexOf(" ") + 1);
            String contentb = b.substring(b.indexOf(" ") + 1);
            if (contenta.equals(contentb)) {
                return ida.compareTo(idb);
            }
            return contenta.compareTo(contentb);
        });
        for (String log : logs) {
            if (!isAlpha(log.charAt(log.indexOf(" ") + 1))) {
                resList.add(log);
            } 
        }
        String[] res = new String[logs.length];
        for (int i = 0; i < logs.length; i++) {
            res[i] = resList.get(i);
        }
        return res;
    }

    private boolean isAlpha(char ch) {
        return 'a' <= ch && ch <= 'z';
    }
}