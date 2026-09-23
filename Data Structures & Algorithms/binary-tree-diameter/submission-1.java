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
    int maxPath =0;
    public int diameterOfBinaryTree(TreeNode root) {
        diameterBST(root);
        return maxPath;
        
    }
    int diameterBST(TreeNode root){
        if(root==null)
            return -1;
        int leftPath = 1+ diameterBST(root.left);
        int rightPath = 1+ diameterBST(root.right);

        int diameterAtThis = leftPath+rightPath;
        maxPath = Math.max(maxPath, diameterAtThis);
        return Math.max(leftPath, rightPath);
    }
}
