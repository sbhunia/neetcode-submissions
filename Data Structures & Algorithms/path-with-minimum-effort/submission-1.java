class Solution {
    int [][] heights;
    int[][] effort;
    int ROW, COL;
    public int minimumEffortPath(int[][] heights) {
        this.heights=heights;
        ROW= heights.length;
        COL = heights[0].length;
        effort = new int[ROW][COL];
        for(int r=0;r<ROW; r++)
            for (int c=0; c<COL; c++)
                effort[r][c]=-1;
        //effort[0][0] = 0;

        dfs(0,0, heights[0][0], 0);

        return effort[ROW-1][COL-1];
    }
    void dfs(int r, int c, int prevHeight, int prevEffort){
        if(r<0 || c<0 || r==ROW || c==COL)
            return;
        int newEffort = Math.max(Math.abs(heights[r][c]-prevHeight), prevEffort);
        
        if(effort[r][c]==-1 ||  newEffort < effort[r][c]){
            effort[r][c] = newEffort;
            dfs(r-1 , c, heights[r][c], effort[r][c]);
            dfs(r+1 , c, heights[r][c], effort[r][c]);
            dfs(r , c-1, heights[r][c], effort[r][c]);
            dfs(r , c+1, heights[r][c], effort[r][c]);
        }
    }
}