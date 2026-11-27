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
    List <List<Integer>> list=new ArrayList<>();
    private void rec(TreeNode r,int sum,List<Integer> l){
        if(r==null){
            return;
        }
        l.add(r.val);
        sum-=r.val;
        if(r.left==null&&r.right==null){
            if(sum==0){
                list.add(new ArrayList<>(l));
            }
        }
        else{
            rec(r.left,sum,l);
            rec(r.right,sum,l);
        }
        l.remove(l.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        rec(root,targetSum,new ArrayList<>());
        return list;
    }
}
