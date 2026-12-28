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
    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();

        int ans = 0;

        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();
            int[] tempo = new int[size];
            int[] org = new int[size];
            HashMap<Integer,Integer> map = new HashMap<>();
            for(int i = 0;i <  size;i++){
                TreeNode temp = q.poll();
                tempo[i] = temp.val;
                org[i] = temp.val;
                map.put(temp.val,i);
                if(temp.left != null){
                    q.offer(temp.left);
                }
                if(temp.right != null){
                    q.offer(temp.right);
                }
            }
            Arrays.sort(tempo);
            for(int i = 0;i<size;i++){
                if(org[i] != tempo[i]){
                    int index = map.get(tempo[i]);
                    map.put(tempo[i],i);
                    map.put(org[i],index);

                    org[index] = org[i];
                    org[i] = tempo[i];
                    ans++;
                }
            }
        }
        return ans;
    }
}