class Solution {
    /*
        Input: paths = [
        "root/a          1.txt(abcd) 2.txt(efgh)",
        "root/c          3.txt(abcd)",
        "root/c/d        4.txt(efgh)",
        "root            4.txt(efgh)"
        ]
        content -> [paths]
        abcd -> [root/a/1.txt]
        efgh -> [root/a/2.txt, root/c/d/4.txt...]

        Output: [["root/a/2.txt","root/c/d/4.txt","root/4.txt"],["root/a/1.txt","root/c/3.txt"]]
    */
    public List<List<String>> findDuplicate(String[] paths) {
        Map<String, List<String>> contentToPaths = new HashMap<>();
        for (String path : paths) {
            String[] parts = path.split(" ");
            String dir = parts[0];
            for (int i = 1; i < parts.length; i++) {
                String curr = parts[i];
                String file = curr.substring(0, curr.indexOf("("));
                String content = curr.substring(curr.indexOf("(") + 1, curr.indexOf(")"));
                contentToPaths.computeIfAbsent(content, k -> new ArrayList<>()).add(dir + "/" + file);
            }
        }                        
        
        return new ArrayList<>(contentToPaths.values()
                                .stream()
                                .filter(list -> list.size() > 1)
                                .toList());
    }
}