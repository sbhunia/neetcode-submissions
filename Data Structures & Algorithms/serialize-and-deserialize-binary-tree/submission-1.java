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

public class Codec {
    static final String nullChild = "N";

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null)
            return nullChild;
        return root.val + "," + serialize(root.left) + ","+ serialize(root.right);
    }

    int i =0;
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] tokens = data.split(",");
        i =0;
        return deserialize(tokens);
        
    }
    TreeNode deserialize(String[] tokens){
        String token = tokens[i++];
        if(i== tokens.length || token.equals(nullChild)){
            return null;
        }
        int val = Integer.parseInt(token);
        TreeNode root = new TreeNode(val);
        root.left = deserialize(tokens);
        root.right= deserialize(tokens);
        return root;
    }
}
