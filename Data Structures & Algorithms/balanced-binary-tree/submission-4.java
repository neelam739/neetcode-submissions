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
    Boolean res=true;
    public boolean isBalanced(TreeNode root) {
       if(root == null) return true;
       height(root);
        return res;
    }
    public int height(TreeNode root){
        if(root==null) return 0;
        int left=height(root.left);
        int right = height(root.right);
        int diff=left-right;
        if(diff > 1 || diff < -1) res= false;

        return Math.max(left, right)+1;
    }
}
