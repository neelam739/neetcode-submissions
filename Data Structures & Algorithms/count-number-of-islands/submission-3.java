class Solution {
 int[][] dim= new int[][]{{-1,0},{0,1},{1,0},{0,-1}};

    public int numIslands(char[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1')
                {
                    bfs(grid,i, j);
                    count++;
                }
            }
        }
        return count;
    }
    public void bfs(char[][] grid,int i, int j){
        Queue<int[]> q= new LinkedList<>();
        q.offer(new int[]{i,j});
        while(!q.isEmpty()){
            int[] curr= q.poll();
            int x=curr[0]; int y=curr[1];
            for(int[] dir: dim){
            int[] cor= dir;
            int x1= cor[0]+x; int y1=cor[1]+y;
            if(x1>=0 && x1<grid.length && y1>= 0 && y1<grid[0].length && grid[x1][y1]=='1'){
                q.offer(new int[]{x1,y1});
                grid[x1][y1]='0';
            }
        }
    }
    }
}
