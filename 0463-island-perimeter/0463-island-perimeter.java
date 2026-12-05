class Solution {
    public int islandPerimeter(int[][] grid) {
        int row=grid.length;
        int col = grid[0].length;
        boolean[][] vis = new boolean[grid.length][col];
        for(int i =0; i<row;i++){
            for(int j =0; j<col;j++){
                if(grid[i][j]==1){
                    return dfs(grid,vis,i,j);
                }
            }
        }
        return 0;
    }
    public int dfs(int[][] grid, boolean vis[][], int row, int col){
        if(row<0 || col<0 || row>=grid.length || col >=grid[0].length || grid[row][col]==0){
            return 1;
        }
        if(vis[row][col]){
            return 0;
        }
        vis[row][col]=true;
        int peri=0;
        peri+=dfs(grid,vis,row+1,col);
        peri+=dfs(grid,vis,row-1,col);
        peri+=dfs(grid,vis,row,col+1);
        peri+=dfs(grid,vis,row,col-1);
        return peri;

    }
    
}