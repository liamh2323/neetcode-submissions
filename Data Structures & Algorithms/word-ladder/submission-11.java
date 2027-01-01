class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(beginWord.length() != endWord.length()) return 0;
        if(!wordList.contains(endWord)) return 0;
        HashSet<String> set = new HashSet<>(wordList);
        int distance = 0;
        Deque<String> q = new ArrayDeque<>();
        q.addFirst(beginWord);
        while(!q.isEmpty()){
            distance++;
            for(int i = q.size(); i > 0; i--){
                String w = q.removeFirst();
                if(w.equals(endWord)) return distance;
                char[] chars = w.toCharArray();
                for (int j = 0; j < chars.length; j++) {
                    char original = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[j] = c;
                        String next = new String(chars);
                        if (set.contains(next)) {
                            q.addLast(next);
                            set.remove(next);
                        }
                    }
                    chars[j] = original;
                }
            }
        }
        return 0;
    }
}
