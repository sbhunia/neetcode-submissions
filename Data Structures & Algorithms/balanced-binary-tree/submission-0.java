/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    boolean balanced = true;
    public boolean isBalanced(TreeNode root) {
        height(root);
        return balanced;
    }
    int height(TreeNode root){
        if(root==null)
            return 0; // leaf node should have height 1.
        int lheight = height(root.left);
        int rheight = height(root.right);
        if(Math.abs(lheight-rheight)>1)
            balanced = false;
        return 1+ Math.max(lheight, rheight);
    }
}
