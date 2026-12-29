class NumMatrix {

    int[][] allSum;

    public NumMatrix(int[][] matrix) {

        /*
        Approach:
        - calculate allSum matrix : prefill 1st row and col in increasing sum, fill other cells as ar[i-1][j] + ar[i][j-1] + matrix[i][j] - ar[i-1][j-1];
        - refactor corner points by replacing r1 as r1 - 1 and c1 as c1-1
        - compute a = r2c1 - r1c1 and b = r2c2 - r1c2
        - return b - a
        */

        //compute allSum matrix
        allSum = new int[matrix.length][matrix[0].length];
        allSum[0][0] = matrix[0][0];

        for(int i = 1; i < matrix[0].length; i++)
            allSum[0][i] = matrix[0][i] + allSum[0][i-1];
        
        for(int j = 1; j < matrix.length; j++)
            allSum[j][0] = matrix[j][0] + allSum[j-1][0];
        
        for(int i = 1; i < matrix.length; i++)
        {
            for(int j = 1; j < matrix[0].length; j++)
            {
                allSum[i][j] = matrix[i][j] + allSum[i-1][j] + allSum[i][j-1] - allSum[i-1][j-1];
            }
        }        
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {

         //refactor corner points
         row1 = row1 - 1;
         col1 = col1 - 1;
        
         int a = (col1 < 0 ? 0: allSum[row2][col1]) - ((row1 < 0 || col1 < 0) ? 0 : allSum[row1][col1]);
         int b = allSum[row2][col2] - (row1 < 0 ? 0 : allSum[row1][col2]);

         return (b-a);
        
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */