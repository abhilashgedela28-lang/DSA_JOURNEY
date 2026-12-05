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
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int count = 0;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        int index = 0;
        if(count %2 == 0){
            index = count/2;
        }
        else{
            index = (count-1)/2;
        }
        ListNode node = head;
        for(int i = 0;i<index;i++){
            node = node.next;
        }
        return node;
    }
}