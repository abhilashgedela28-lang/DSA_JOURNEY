/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode temp = head;
        Stack<ListNode> st = new Stack<>();
        ListNode y = head;
        ListNode x = null;

        while(temp != null){
            for(int i = 1;i<=k;i++){
                if(temp == null){
                    x.next = y;
                    return head;
                }
                st.push(temp);
                temp = temp.next;
            }
            while(!st.isEmpty()){
                if(x == null){
                    x = st.peek();
                    head = x;
                    st.pop();
                }
                else{
                    x.next = st.peek();
                    st.pop();
                    x = x.next;
                }
            }
            x.next = temp;
            y = temp;
        }
        return head;

    }
}