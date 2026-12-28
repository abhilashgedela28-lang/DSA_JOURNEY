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
    class Pair{
        int val;
        TreeNode next;
        public Pair(int val,TreeNode next){
            this.val = val;
            this.next = next;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        Pair p = new Pair(1,root);
        q.offer(p);
        int max = 0;
        while(!q.isEmpty()){
            int n = q.size();
            int start = 0;
            int end = 0;

            for(int i = 0;i<n;i++){
                Pair pair = q.poll();
                Pair sam;
                if(i == 0){
                    start = pair.val;
                }
                if(i == n-1){
                    end = pair.val;
                }
                if(pair.next.left != null){
                    sam = new Pair(pair.val*2,pair.next.left);
                    q.offer(sam);
                }
                if(pair.next.right != null){
                    sam = new Pair(pair.val*2+1,pair.next.right);
                    q.offer(sam);
                }
            }
            max = Math.max(max,end-start+1);
        }
        return max;
    }
}