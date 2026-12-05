class Solution {
    int ROW, COL;
    int[][] heights;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        this.heights=heights;
        ROW = heights.length;
        COL = heights[0].length;
        boolean[][] pacific= new boolean[ROW][COL];
        boolean[][] atlantic=new boolean[ROW][COL];

        for(int c=0; c<COL; c++){
            dfs(pacific, 0, c, 0);
            dfs(atlantic, ROW-1, c, 0);
        }
        for(int r=0; r<ROW; r++){
            dfs(pacific, r, 0, 0);
            dfs(atlantic, r, COL-1, 0);
        }

        List<List<Integer>> result = new ArrayList<>();

        for(int r=0; r< ROW; r++)
            for(int c=0; c<COL; c++){
                if(atlantic[r][c] && pacific[r][c]){
                    List<Integer> cell = new ArrayList<>();
                    cell.add(r);
                    cell.add(c);
                    result.add(cell);
                }
            }
        return result;
    }

    void dfs(boolean[][] ocean, int r, int c, int prevHeight){
        if(r<0|| r>=ROW || c<0 || c>=COL)
            return;
        if(ocean[r][c])
            return; // already visited
        if(heights[r][c]<prevHeight) // water can't flow
            return;
        ocean[r][c] =true;
        dfs(ocean, r+1, c, heights[r][c]);
        dfs(ocean, r-1, c, heights[r][c]);
        dfs(ocean, r, c+1, heights[r][c]);
        dfs(ocean, r, c-1, heights[r][c]);
    }
}
