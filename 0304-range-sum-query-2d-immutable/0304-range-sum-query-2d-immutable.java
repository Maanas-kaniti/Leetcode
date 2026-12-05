class NumMatrix {
    int[][] mat;

    public NumMatrix(int[][] mat) {
        this.mat = mat;
        for (int i = 1; i < mat[0].length; i++) {
            mat[0][i] = mat[0][i] + mat[0][i - 1];
        }
        for (int i = 1; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (j == 0) {
                    mat[i][j] = mat[i][j] + mat[i - 1][j];
                } else {
                    mat[i][j] = mat[i][j] + mat[i - 1][j]
                            + mat[i][j - 1] - mat[i - 1][j - 1];
                }
            }
        }
    }

    public int sumRegion(int r1, int c1, int r2, int c2) {
        int sum = mat[r2][c2];
        if (r1 > 0)
            sum -= mat[r1 - 1][c2];
        if (c1 > 0)
            sum -= mat[r2][c1 - 1];
        if (r1 > 0 && c1 > 0)
            sum += mat[r1 - 1][c1 - 1];
        return sum;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */