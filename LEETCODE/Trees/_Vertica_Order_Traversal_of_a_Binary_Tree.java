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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer,List<int[]>> map = new TreeMap<>();
        List<List<Integer>> ans = new ArrayList<>();
        inorder(root,0,0,map);
        for(int key: map.keySet()){
            List<int[]> sub = map.get(key);
            Collections.sort(sub,(a,b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
            List<Integer> res = new ArrayList<>();
            for(int[] p: sub){
                res.add(p[1]);
            }
            ans.add(res);
        }
        return ans;
    }

    public void inorder(TreeNode node,int row, int val,TreeMap<Integer,List<int[]>> map){
        if(node == null){
            return ;
        }
        inorder(node.left,row+1,val-1,map);
        if(map.containsKey(val)){
            List<int[]> list = map.get(val);
            list.add(new int[]{row,node.val});
            map.put(val,list);
        }
        else{
            List<int[]> list = new ArrayList<>();
            list.add(new int[]{row,node.val});
            map.put(val,list);
        }
        inorder(node.right,row+1,val+1,map);
    }
}