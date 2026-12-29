public class Solution {
    private int ROWS, COLS;
    private int[][] dir = new int[][]{
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public void solve(char[][] board) {
        ROWS = board.length;
        COLS = board[0].length;
        Queue<int[]> q = new LinkedList<>();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if ((r == 0 || r == ROWS - 1 ||
                    c == 0 || c == COLS - 1) &&
                    board[r][c] == 'O') {
                    q.offer(new int[]{r, c});
                }
            }
        }

        bfs(board,q);

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == 'T') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void bfs(char[][] board,Queue<int[]> q) {
       
        while (!q.isEmpty()) {
            int[] cell = q.poll();
            int r = cell[0], c = cell[1];
            if (board[r][c] == 'O') {

                board[r][c] = 'T';
                for (int[] d : dir) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < ROWS && 
                    nc >= 0 && nc < COLS) {
                        q.offer(new int[]{nr, nc});
                    }
                }
            
            }
        }
    }
}