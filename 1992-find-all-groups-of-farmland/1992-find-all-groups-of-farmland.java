class Solution {
    public void dfs(int[][] land, int i, int j, int[] arr) {
        int m = land.length;
        int n = land[0].length;
        if (i < 0 || i >= m)
            return ;
        if (j < 0 || j >= n)
            return ;
        if(land[i][j]!=1) return;
        if (land[i][j] == 1) {
            land[i][j] = -1;
            if (i > arr[0] || j > arr[1]) {
                arr[0] = i;
                arr[1] = j;
            }
        }
        dfs(land , i+1 , j , arr);
        dfs(land , i-1 , j , arr);
        dfs(land , i , j-1 , arr);
        dfs(land , i , j+1 , arr);

    }

    public int[][] findFarmland(int[][] land) {
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[i].length; j++) {
                if (land[i][j] == 1) {
                    int[] arr = new int[4];
                    arr[0] = i;
                    arr[1] = j;
                    
                    int[] r =new int[2];
                    r[0] = i;
                    r[1] = j;
                    dfs(land, i, j, r);
                    arr[2] = r[0];
                    arr[3] = r[1]; 
                    res.add(arr);
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}