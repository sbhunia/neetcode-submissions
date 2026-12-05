class Solution {
    /* Go through the rows and columns to use row 0 and col 0 as indicator of which row and column needs to be painted. 
    */


    public void setZeroes(int[][] matrix) {

        boolean r0 = false, c0 = false;
        int ROW = matrix.length;
        int COL = matrix[0].length;

        for(int i=0; i< ROW; i++)
            if(matrix[i][0]==0){
                c0 = true;
                break;
            }
        for(int i=0; i< COL; i++)
            if(matrix[0][i]==0){
                r0 = true;
                break;
            }
        
        for(int r=1; r<ROW; r++)
            for(int c=1; c<COL; c++)
                if(matrix[r][c]==0){
                    matrix[0][c] =0;
                    matrix[r][0] = 0;
                }
        for(int r=1; r<ROW; r++)
            if(matrix[r][0]==0)
                for(int c=1; c<COL; c++)
                    matrix[r][c] =0;
        
        for(int c=1; c<COL; c++)
            if(matrix[0][c]==0)
                for(int r=1; r<ROW; r++)
                    matrix[r][c]=0;
        
        if(r0)
            for(int c=0; c<COL; c++)
                    matrix[0][c] =0;
        if(c0)
            for(int r=0; r<ROW; r++)
                matrix[r][0]=0;
        
    }
}
