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
    List<List<Integer>> list ;
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        list = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        if(root == null){
            return list;
        }
        recur(root,targetSum,sub);
        return list;
    }

    public void recur(TreeNode node,int target,List<Integer> sub){
        if(node.left == null && node.right == null){
            if(target == node.val){
                sub.add(node.val);
                list.add(new ArrayList<>(sub));
                sub.remove(sub.size()-1);
            }
            return;
        }
        sub.add(node.val);
        if(node.left != null){
            recur(node.left,target - node.val,sub);
        }
        if(node.right != null){
            recur(node.right,target-node.val,sub);
        }
        sub.remove(sub.size()-1); 
          
    }
}