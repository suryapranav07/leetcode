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
    private int c=0;
    public int[] fs(TreeNode root){
        if(root==null){
            return new int[]{0,0};
        }
        int[] l=fs(root.left);
        int[] r=fs(root.right);
        int sum=root.val+l[0]+r[0];
        int nodes=1+l[1]+r[1];
        int avg=sum/nodes;
        if(root.val==avg){
            c++;
        }
        return new int[]{sum,nodes};
    }
    public int averageOfSubtree(TreeNode root) {
        fs(root);
        return c;
    }
}
