public class Solution {
    int[][] dir = {{0,1},{0,-1},{1,0},{-1,0}};

    public int orangesRotting(int[][] grid) {

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == 2)
                    q.add(new int[]{i,j});

                if (grid[i][j] == 1)
                    fresh++;
            }
        }

        return bfs(grid, q, fresh);
    }

    public int bfs(int[][] grid, Queue<int[]> q, int fresh) {

        int time = 0;

        while (!q.isEmpty() && fresh > 0) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int[] curr = q.poll();
                int r = curr[0], c = curr[1];

                for (int[] d : dir) {
                    int x1 = d[0] + r, y1 = d[1] + c;

                    if (x1 >= 0 && x1 < grid.length &&
                        y1 >= 0 && y1 < grid[0].length &&
                        grid[x1][y1] == 1) {

                        grid[x1][y1] = 2;
                        q.add(new int[]{x1,y1});
                        fresh--;
                    }
                }
            }

            time++;
        }

        return fresh == 0 ? time : -1;
    }
}