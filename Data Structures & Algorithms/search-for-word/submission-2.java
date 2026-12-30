class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        char[] carr = word.toCharArray();
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == carr[0]);
                if(find(0,i,j,carr,board,visited)) return true;
            }
        }
        return false;
    }

    public boolean find (int ci, int i , int j,char[] carr, char[][] board, boolean[][] visited){
        if(ci == carr.length) return true;
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length) return false;
        if(visited[i][j]) return false;
        visited[i][j] = true;
        boolean f = false;
        boolean b = false;
        boolean u = false;
        boolean d = false;
        if(carr[ci] == board[i][j]){
            f = find(ci+1,i+1,j,carr,board,visited);
            b = find(ci+1,i-1,j,carr,board,visited);
            u = find(ci+1,i,j+1,carr,board,visited);
            d = find(ci+1,i,j-1,carr,board,visited);
        }
        visited[i][j] = false;
        return(f || b || u || d);
    }
}
