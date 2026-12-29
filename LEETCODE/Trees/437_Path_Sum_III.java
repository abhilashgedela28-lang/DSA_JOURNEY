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
    HashMap<Long,Integer> map;
    int ans;
    public int pathSum(TreeNode root, int targetSum) {
        map = new HashMap<>();
        map.put(0L,1);
        ans = 0;
        recursion(root,targetSum,0L);
        return ans;
    }

    public void recursion(TreeNode root,int target,long curr){
        if(root == null){
            return;
        }
        
        curr += root.val;
        if(map.containsKey(curr-target)){
            ans+= map.get(curr-target);
            
            // map.put(curr,map.getOrDefault(curr,0)+1);
        }
        map.put(curr,map.getOrDefault(curr,0)+1);
            
        // System.out.println(map +" "+ans);
        recursion(root.left,target,curr);
        
        recursion(root.right,target,curr);
        
        
        map.put(curr,map.getOrDefault(curr,0)-1);
        // else{
        //     map.put(curr-target,map.getOrDefault(curr-target,0)-1);
        // }
        curr -= root.val;
            // System.out.println(map);
    }
}