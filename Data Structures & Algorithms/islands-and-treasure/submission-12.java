class Solution {
    public final int INF = 2147483647;
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                if(grid[r][c] == 0){
                    q.offer(new int[]{r,c});
                    visited[r][c] = true;
                }
            }
        }
        int level = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] chest = q.poll();
                int r = chest[0];
                int c = chest[1];
                grid[r][c] = level;

                if (r + 1 < rows && grid[r + 1][c] != -1 && !visited[r + 1][c]) {
                    visited[r + 1][c] = true;
                    q.offer(new int[]{r + 1, c});
                }
                if (r - 1 >= 0 && grid[r - 1][c] != -1 && !visited[r - 1][c]) {
                    visited[r - 1][c] = true;
                    q.offer(new int[]{r - 1, c});
                }
                if (c + 1 < cols && grid[r][c + 1] != -1 && !visited[r][c + 1]) {
                    visited[r][c + 1] = true;
                    q.offer(new int[]{r, c + 1});
                }
                if (c - 1 >= 0 && grid[r][c - 1] != -1 && !visited[r][c - 1]) {
                    visited[r][c - 1] = true;
                    q.offer(new int[]{r, c - 1});
                }
            }
            level++;
        }
    }  
}
