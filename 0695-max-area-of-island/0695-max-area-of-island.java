class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int ans =0;
        for(int i =0;i<row;i++){
            for(int j =0; j<col ;j++){
                if(grid[i][j]==1){
                    int area = dfs(grid,i,j);
                     ans = Math.max(ans,area);
                }
            }
 
        }
        return ans;
    }
    public int dfs(int[][] grid, int i , int j){
        if(i<0 || j < 0 || i >=grid.length || j>=grid[0].length || grid[i][j]==0){
            return 0;
        }
        grid[i][j]=0;
        int area = 1;
        area+=dfs(grid,i-1,j);
        area+=dfs(grid,i+1,j);
        area+=dfs(grid,i,j-1);
        area+=dfs(grid,i,j+1);
        return area;
    }

}