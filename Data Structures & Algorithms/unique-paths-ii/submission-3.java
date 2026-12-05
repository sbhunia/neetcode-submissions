class Solution {
    int dp [][];
    int[][] obstacleGrid;
    int ROW, COL;
    static final int UNCHARTED =-1;
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        this.obstacleGrid = obstacleGrid;
        ROW = obstacleGrid.length;
        COL = obstacleGrid[0].length;
        dp = new int[ROW][COL];
        for(int i=0; i<ROW; i++)
            for (int j =0; j< COL; j++)
                dp[i][j] = UNCHARTED;
        if(obstacleGrid[ROW-1][COL-1] == 1)
            return 0;
        dp[ROW-1][COL-1] = 1;
        return uniquePathsWithObstacles(0,0);
        
    }
    int uniquePathsWithObstacles(int r, int c){
        if(r>=ROW || c>=COL)
            return 0;
        if(dp[r][c] != UNCHARTED)
            return dp[r][c];
        if(obstacleGrid[r][c] == 1){ // then obstacle
            dp[r][c] = 0;
            return dp[r][c];
        }
        dp[r][c] = uniquePathsWithObstacles(r+1, c) + uniquePathsWithObstacles(r, c+1);
        return dp[r][c];
    }

}