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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null){
            return false;
        }
        return recur(root,targetSum);
    }

    public boolean recur(TreeNode root, int target){
        if(root.left == null && root.right == null){
            if(target == root.val){
                return true;
            }
            return false;
        }

        boolean left = false;
        if(root.left!= null) left =  recur(root.left,target-root.val);
        boolean right = false;
        if (root.right != null) right = recur(root.right,target-root.val);

        return left || right;
    }
}