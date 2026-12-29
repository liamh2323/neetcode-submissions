class Solution {
    public int openLock(String[] deadends, String target) {
        HashSet<String> visited = new HashSet<>();
        Queue<String> q = new ArrayDeque<>();
        for(int i=0; i < deadends.length; i++){
            if(deadends[i].equals("0000")) return -1;
            visited.add(deadends[i]);
        }
        visited.add("0000");
        q.add("0000");
        int distance = 0;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i <size; i++){
                String s = q.poll();
                if(s.equals(target)) return distance;
                for(String n: children(s)){
                    if(!visited.contains(n)){
                        q.offer(n);
                        visited.add(n);
                    }
                }

            }
            distance++;
        }
        return -1;
    }

    private List<String> children(String lock) {
    List<String> res = new ArrayList<>();
    for (int i = 0; i < 4; i++) {
        char[] arr = lock.toCharArray();
        arr[i] = (char) (((arr[i] - '0' + 1) % 10) + '0');
        res.add(new String(arr));
        arr = lock.toCharArray();
        arr[i] = (char) (((arr[i] - '0' - 1 + 10) % 10) + '0');
        res.add(new String(arr));
    }
    return res;
    }

}