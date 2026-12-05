class NumMatrix {
    int[][] sum;
    public NumMatrix(int[][] matrix) {
        int ROW = matrix.length;
        int COL= matrix[0].length;
        sum = new int[ROW][COL];

        // for(int r=0;r<ROW; r++)
        //      for(int c=0; c<COL; c++){
        //         sum[r][c]=0;
        //         for(int i=0; i<=r; i++)
        //             for(int j=0; j<=c; j++)
        //                 sum[r][c]+= matrix[i][j];
        //      }

        sum[0][0] = matrix[0][0];
        for(int c=1; c<COL; c++)
            sum[0][c] = sum[0][c-1] + matrix[0][c];
        for(int r=1; r<ROW; r++)
            sum[r][0] = sum[r-1][0] + matrix[r][0];
        for(int r=1;r<ROW; r++)
            for(int c=1; c<COL; c++)
                sum[r][c]= sum[r][c-1]+sum[r-1][c] - sum[r-1][c-1] + matrix[r][c];        
    }

    int getSum(int r, int c){
        if(r<0 || c<0)
            return 0;
        return sum[r][c];
    }
    
    public int sumRegion(int r1, int c1, int r2, int c2) {
        return getSum(r2,c2) 
            - getSum(r2, c1-1) - getSum(r1-1, c2)
            +getSum(r1-1, c1-1);
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */