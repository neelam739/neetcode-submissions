class Solution {
    int[][] dir= new int[][]{{0,-1},{-1,0},{1,0},{0,1}};
    public void islandsAndTreasure(int[][] grid) {

      for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid[0].length;j++){
            if(grid[i][j]==0){
                bfs(grid, i, j);
            }
        }
      }

    }
    public void bfs(int[][] grid, int i, int j){
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{i,j});
     
        while(!q.isEmpty()){
            int[] curr= q.poll();
            int r=curr[0], c=curr[1];
           for(int[] d:dir){
                int x1=d[0]+r,y1=d[1]+c;
                if(x1<grid.length && x1>=0 && y1<grid[0].length && y1>=0 && grid[x1][y1] > grid[r][c] + 1){
                    q.add(new int[]{x1,y1});
                    grid[x1][y1] = grid[r][c] + 1;
                   }

            }
        }


    }
}
