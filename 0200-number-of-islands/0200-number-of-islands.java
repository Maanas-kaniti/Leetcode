class Solution {
    public void dfs(char[][] grid , int i , int j){
        int m = grid.length;
        int n = grid[0].length;
        if(i<0 || i>=m) return ;
        if(j<0 || j>=n) return ;
        if(grid[i][j]=='0' || grid[i][j]=='2') return ;
        
        if(grid[i][j]=='1') grid[i][j] = '2';
        dfs(grid,i-1,j);
        dfs(grid,i+1,j);
        dfs(grid,i,j+1);
        dfs(grid,i,j-1);
    }
    public int numIslands(char[][] grid) {
        int res = 0;
        for(int i = 0;i<grid.length;i++){
            for(int j = 0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    res++;
                    dfs(grid,i,j);
                }
            }
        }
        return res;
    }
}