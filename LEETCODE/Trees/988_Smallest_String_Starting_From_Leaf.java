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
    List<String> ans;
    public String smallestFromLeaf(TreeNode root) {
        ans = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        recur(root,str);
        Collections.sort(ans,(a,b) -> {return a.compareTo(b);});
        return ans.get(0);
    }

    public void recur(TreeNode root,StringBuilder str){
        if(root.left == null && root.right == null){
            str.append((char)(root.val+97));
            System.out.println(str.toString());
            ans.add(str.reverse().toString());
            str.deleteCharAt(0);
            str.reverse();
            // str.deleteCharAt(str.length()-1);
            return;
        }

        char ch = (char)(root.val + 97);
        str.append(ch);
        if(root.left != null){
            recur(root.left,str);
        }

        if(root.right != null){
            recur(root.right,str);
        }
        str.deleteCharAt(str.length()-1);
    }
}