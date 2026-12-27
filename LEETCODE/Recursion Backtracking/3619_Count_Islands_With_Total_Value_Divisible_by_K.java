class Solution {
    public int countIslands(int[][] grid, int k) {
        int count = 0;
        for(int i = 0;i<grid.length;i++){
            for(int j = 0;j<grid[0].length;j++){
                if(grid[i][j] != 0){
                    long val = dfs(i,j,grid);
                    if(val %k == 0L){
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public long dfs(int i,int j,int[][] grid){
        if(i < 0 || i >= grid.length || j < 0 || j >= grid[0].length){
            return 0L;
        }
        if(grid[i][j] != 0){
            int val = grid[i][j];
            grid[i][j] = 0;
            return val+ dfs(i+1,j,grid)+ 
             dfs(i-1,j,grid)+ 
             dfs(i,j+1,grid)+ 
             dfs(i,j-1,grid);
        }
        return 0L;
    }
}