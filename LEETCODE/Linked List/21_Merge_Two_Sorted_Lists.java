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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode temp1 = list1;
        ListNode temp2 = list2;
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        while(temp1 != null || temp2 != null){
            ListNode node = new ListNode();
            if(temp1 == null){
                node.val = temp2.val;
                temp2 = temp2.next;
                
            }
            else if(temp2 == null){
                node.val = temp1.val;
                temp1 = temp1.next;
            }
            else if(temp1.val <= temp2.val){
                node.val = temp1.val;
                temp1 = temp1.next;
            }
            else{
                node.val = temp2.val;
                temp2 = temp2.next;
            }
            current.next = node;
            current = current.next;
        }
        return dummy.next;
    }
}