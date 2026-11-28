/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
    private ListNode currh;
    private int length(ListNode head){
        int c=0;
        while(head!=null){
            c++;
            head=head.next;
        }
        return c;
    }
    private TreeNode bst(int left, int right){
        if(left>right){
            return null;
        }
        int mid=left+(right-left)/2;
        TreeNode lc=bst(left,mid-1);
        TreeNode root=new TreeNode(this.currh.val);
        root.left=lc;
        this.currh=this.currh.next;
        TreeNode rc=bst(mid+1,right);
        root.right=rc;
        return root;
    }
    public TreeNode sortedListToBST(ListNode head) {
        if(head==null){
            return null;
        }
        int size=length(head);
        this.currh=head;
        return bst(0,size-1);
    }
}
