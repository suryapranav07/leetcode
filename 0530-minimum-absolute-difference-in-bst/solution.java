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
    private int md=Integer.MAX_VALUE;
    private Integer prev=null;
    private void inorder(TreeNode node){
        if(node==null){
            return;
        }
        inorder(node.left);
        if(prev!=null){
            md=Math.min(md,node.val-prev);
        }
        prev=node.val;
        inorder(node.right);
    }
    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return md;
    }
}
