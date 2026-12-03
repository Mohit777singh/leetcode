class Solution {
    public int numEnclaves(int[][] grid) {
       int r = grid.length;
       int c = grid[0].length;
       for(int i =0; i<r;i++){
        if(grid[i][0]==1){
            dfs(grid,i,0);
        }
        if(grid[i][c-1]==1){
            dfs(grid,i,c-1);
        }
       } 
       for(int j=0;j<c;j++){
        if(grid[0][j]==1){
            dfs(grid,0,j);
        }
        if(grid[r-1][j]==1){
            dfs(grid,r-1,j);
        }
       }
       int cnt=0;
       for(int i =0; i<r;i++){
        for(int j=0; j<c;j++){
            if(grid[i][j]==1){
                cnt++;
            }
        }
       }
       return cnt;
    }
    public void dfs(int[][] grid, int row, int col){
        if(row < 0 || col < 0 ||row >= grid.length ||col >= grid[0].length ||grid[row][col] == 0){
            return;
        }
        grid[row][col] = 0;
        dfs(grid, row+1, col);
        dfs(grid, row-1, col);
        dfs(grid, row, col+1);
        dfs(grid, row, col-1);
    }
}