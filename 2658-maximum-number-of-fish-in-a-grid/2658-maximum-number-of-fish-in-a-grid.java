class Solution {
    public int findMaxFish(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int ans =0;
        for(int i =0 ;i<row;i++){
            for(int j =0; j<col;j++){
                if(grid[i][j]!=0){
                    int maX = dfs(grid,i,j);
                    ans = Math.max(ans,maX);
                }
            }
        }
        return ans;
    }
    public int dfs(int[][]grid, int i, int j){
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0) {
            return 0;
        }
        int fish = grid[i][j];
        grid[i][j]=0;
        int ans = fish; 
        ans += dfs(grid, i - 1, j);
        ans += dfs(grid, i + 1, j);
        ans += dfs(grid, i, j - 1);
        ans += dfs(grid, i, j + 1);
        return ans;
    }
}