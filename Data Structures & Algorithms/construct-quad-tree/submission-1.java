/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    int[][] grid;
    public Node construct(int[][] grid) {
        this.grid=grid;
        return construct(0, grid.length-1, 0, grid.length-1);
    }
    // check if all values in grid is same
    boolean sameValGrid(int sRow, int eRow, int sCol, int eCol){
        int val = grid[sRow][sCol];
        for(int r = sRow; r<=eRow; r++)
            for(int c = sCol; c<=eCol; c++)
                if(val!=grid[r][c])
                    return false;
        return true;
    }
    Node construct(int sRow, int eRow, int sCol, int eCol){
        if (sameValGrid(sRow, eRow, sCol, eCol)){
            boolean val = grid[sRow][sCol]==1;
            return new Node(val, true);
        }
        Node newNode = new Node();
        newNode.topLeft = construct(sRow, (sRow+eRow)/2, sCol, (sCol+eCol)/2);
        newNode.topRight = construct(sRow, (sRow+eRow)/2, (sCol+eCol)/2+1, eCol);
        newNode.bottomLeft = construct((sRow+eRow)/2+1, eRow, sCol, (sCol+eCol)/2);
        newNode.bottomRight = construct((sRow+eRow)/2+1, eRow, (sCol+eCol)/2+1, eCol);
        return newNode;
    }

}