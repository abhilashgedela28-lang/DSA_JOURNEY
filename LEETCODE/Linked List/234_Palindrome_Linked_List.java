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
    public boolean isPalindrome(ListNode head) {
        ListNode temp = head;
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        temp = slow;
        ListNode prev = null;
        while(temp!= null){
            ListNode front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }

        ListNode secondhalf = prev;
        temp = head;
        while(secondhalf!= null){
            if(temp.val != secondhalf.val){
                return false;
            }
            temp = temp.next;
            secondhalf = secondhalf.next;
        }
        return true;
    }
}