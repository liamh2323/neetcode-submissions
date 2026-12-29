class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for(int r = 0; r < rows; r++){
            if(board[r][0] == 'O') mark(r,0,rows,cols,board,visited);
            if(board[r][cols-1] == 'O') mark(r,cols-1,rows,cols,board,visited);
            visited[r][0] = true;
            visited[r][cols-1] = true;
        }
        for(int c = 0; c < cols; c++){
            if(board[0][c] == 'O') mark(0,c,rows,cols,board,visited);
            if(board[rows-1][c] == 'O') mark(rows-1,c,rows,cols,board,visited);
            visited[0][c] = true;
            visited[rows-1][c] = true;
        }
        for(int r = 1; r < rows-1; r++){
            for(int c = 1; c < cols-1; c++){
                if(visited[r][c])continue;
                if(board[r][c] == 'O'){
                    board[r][c] = 'X';
                }
            }
        }
    }

    public void mark(int r, int c,int rows, int cols, char[][] board, boolean[][] visited){
        if(r < 0 || r >= rows || c < 0 || c >= cols) return;
        if(visited[r][c]) return;
        if(board[r][c] == 'X') return;
        if(board[r][c] == 'O') visited[r][c] = true;
        mark(r+1,c,rows,cols,board,visited);
        mark(r-1,c,rows,cols,board,visited);
        mark(r,c+1,rows,cols,board,visited);
        mark(r,c-1,rows,cols,board,visited);
        return;
    }
}
