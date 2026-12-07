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
    public void reorderList(ListNode head) {

        Stack<ListNode> st = new Stack<>();

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        if(fast != null){
            slow = slow.next;
        }

        while(slow != null){
            st.add(slow);
            slow = slow.next;
        }

        fast = head;
        ListNode front = null;

        while(st.size() >0 && fast.next!= null){
            front = fast.next;
            fast.next = st.pop();
            fast.next.next = front;
            fast = front;
        }
        
        fast.next = null;
    }
}