class Solution {
    public void dfs(int[][] image,int sr,int sc,int color,int original){
        int m = image.length;
        int n = image[0].length;
        if(sr<0 || sr >=m) return;
        if(sc<0 || sc>=n) return ;
        if(image[sr][sc]!=original) return;
        if(image[sr][sc]==color) return;
        image[sr][sc] = color;
        dfs(image,sr-1,sc,color,original);
        dfs(image,sr+1,sc,color,original);
        dfs(image,sr,sc-1,color,original);
        dfs(image,sr,sc+1,color,original);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        dfs(image , sr,sc,color,image[sr][sc]);
        return image;
    }
}