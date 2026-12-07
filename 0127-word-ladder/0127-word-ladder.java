class Solution {
    /**
         hot ----> dot------->dog----->cog
          \---->lot-/-->log--/---->----/

         hot : [dot, lot]
         dot : [hot, dog, lot]
         dog : [dot, cog, log]
         cog : [dog, log]
         log : [dog, cog, lot]
         lot : [hot, dot, log]

        create graph from word list
        put all the words which are one distance away from 
        begin word into queue
        apply multisource bfs
        check shortest path to end word
     */
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Map<String, List<String>> graph = buildGraph(wordList);
        for (Map.Entry<String, List<String>> entry : graph.entrySet()) {
            System.out.print(entry.getKey() + " : ");
            for (String nb : entry.getValue()) {
                System.out.print(nb + ",");
            }
            System.out.println();
        }
        Queue<Pair<String, Integer>> queue = new LinkedList<>(); // Pair("hot", distance)
        Set<String> visited = new HashSet<>();
        for (String word : wordList) {
            if (word.equals(beginWord)) {
                queue.offer(new Pair(word, 0));
                visited.add(word);
                continue;
            }
            for (int i = 0; i < word.length(); i++) {
                for (int ch = 0; ch < 26; ch++) {
                    char replaceChar = (char)(ch + 'a');
                    String closestWord = word.substring(0,i) + replaceChar + word.substring(i + 1, word.length());
                    if (word.equals(closestWord)) continue; // avoid same word to itself
                    if (closestWord.equals(beginWord)) {
                        queue.offer(new Pair(word, 1));
                        visited.add(word);
                    }
                }
            }
        }
        
        while (!queue.isEmpty()) {
            Pair<String, Integer> front = queue.poll();
            String currWord = front.getKey();
            int currDist = front.getValue();
            if (currWord.equals(endWord)) return currDist + 1;
            for (String nb : graph.get(currWord)) {
                if (visited.add(nb))
                    queue.offer(new Pair(nb, currDist + 1));
            }
        }
        return 0;
    }

    private Map<String, List<String>> buildGraph(List<String> wordList) {
        Map<String, List<String>> graph = new HashMap<>();
        for (String word : wordList) {
            graph.put(word, new ArrayList<>());
            for (int i = 0; i < word.length(); i++) {
                for (int ch = 0; ch < 26; ch++) {
                    char replaceChar = (char)(ch + 'a');
                    String closestWord = word.substring(0,i) + replaceChar + word.substring(i + 1, word.length());
                    if (word.equals(closestWord)) continue; // avoid adding same word to itself
                    if (graph.containsKey(closestWord)) {
                        graph.get(closestWord).add(word);
                        graph.get(word).add(closestWord);
                    }
                }
            }
        }
        return graph;
    }
}