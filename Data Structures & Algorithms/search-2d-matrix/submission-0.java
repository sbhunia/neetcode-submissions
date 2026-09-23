class Solution {
    /*
    flatten the 2D array to a 1D array.
    length = m*n. Do binary search

    COL = 4

    index x = 5; ro=1,col=1
    index 4
    */
    public boolean searchMatrix(int[][] matrix, int target) {
        int ROW = matrix.length;
        int COL = matrix[0].length;
        
        int l=0, r=ROW*COL-1;

        while(l<=r){
            int m = l+(r-l)/2;

            int row = m/COL;
            int col = m%COL;
            
            if(target == matrix[row][col])
                return true;
            if(target > matrix[row][col]) // search in the right half
                l=m+1;
            else // search in lower half
                r=m-1;  
        }
        return false;
    }
}
