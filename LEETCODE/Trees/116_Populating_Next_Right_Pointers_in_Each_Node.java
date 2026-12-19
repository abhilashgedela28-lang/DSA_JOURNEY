/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        Queue<Node> q = new LinkedList<>();
        if(root == null){
            return null;
        }
        q.offer(root);

        while(q.size() > 0){
            Node prev = q.poll();
            int n = q.size();
            if(prev.left != null){
                    q.offer(prev.left);
            }
            if(prev.right != null){
                q.offer(prev.right);
            }
            for(int i = 0;i<n;i++){
                Node curr = q.poll();
                if(curr.left != null){
                    q.offer(curr.left);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                }
                prev.next = curr;
                prev = prev.next;
            }
        }
        return root;
    }
}