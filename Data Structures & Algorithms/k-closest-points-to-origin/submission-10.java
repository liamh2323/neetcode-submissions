class Solution {
    public int[][] kClosest(int[][] points, int k) {
      PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            int distA = a[0] * a[0] + a[1] * a[1];
            int distB = b[0] * b[0] + b[1] * b[1];
            return Integer.compare(distB, distA);
      });
        for(int i = 0; i< points.length; i++){
            pq.offer(points[i]);
            if(pq.size() > k){
                pq.poll();
            }
        }
        int[][] closest = new int[k][k];
        int i = 0;
        while(!pq.isEmpty()){
            closest[i] = pq.poll();
            i++;
        }
        return closest;
    }
}
