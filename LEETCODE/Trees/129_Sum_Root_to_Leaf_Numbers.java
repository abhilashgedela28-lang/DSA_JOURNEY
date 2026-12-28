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
    long ans = 0L;
    public int sumNumbers(TreeNode root) {
        func(root,0L);
        return (int)ans;
    }

    public void func(TreeNode root, long val){
        if(root.left == null && root.right == null){
            ans += val *10L + root.val;
            return;
        }
        if(root.left != null){
            func(root.left,val * 10L + root.val);
        }
        if(root.right != null){
             func(root.right, val * 10L + root.val);
        }
       
    }
}