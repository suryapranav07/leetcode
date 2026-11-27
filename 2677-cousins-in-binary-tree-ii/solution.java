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
    private void dfs(TreeNode[] arr){
        if(arr.length==0){
            return;
        }
        int sum=0;
        for(TreeNode node:arr){
            if(node==null){
                continue;
            }
            if(node.left!=null){
                sum+=node.left.val;
            }
            if(node.right!=null){
                sum+=node.right.val;
            }
        }
        TreeNode[] carr=new TreeNode[arr.length*2];
        int ind=0;
        for(TreeNode node:arr){
            int cs=0;
            if(node.left!=null){
               cs+=node.left.val;
            }
            if(node.right!=null){
               cs+=node.right.val;
            }
            if(node.left!=null){
                node.left.val=sum-cs;
                carr[ind++]=node.left;
            }
            if(node.right!=null){
                node.right.val=sum-cs;
                carr[ind++]=node.right;
            }
        }
        dfs(java.util.Arrays.copyOf(carr,ind));
    }
    public TreeNode replaceValueInTree(TreeNode root) {
        if(root==null){
            return null;
        }
        root.val=0;
        dfs(new TreeNode[]{root});
        return root;
    }
}
