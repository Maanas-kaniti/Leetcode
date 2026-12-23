class Solution {

    public int dfs(int[][] grid, int i, int j) {
        int m = grid.length;
        int n = grid[0].length;
        int sum = 0;
        if (i < 0 || i >= m)
            return 0;
        if (j <0 || j >= n)
            return 0;
        if (grid[i][j] !=1)
            return 0;
        
        if (grid[i][j] == 1)
            grid[i][j] = -1;

        int up = dfs(grid, i - 1, j);

        int down = dfs(grid, i + 1, j);

        int right = dfs(grid, i, j - 1);

        int left = dfs(grid, i, j + 1);

        return 1 + up + left + down + right;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    max = Math.max(max, dfs(grid, i, j));
                }
            }
        }
        return max;
    }
}