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
    class Pair{
        int val;
        ListNode next;
        public Pair(int val, ListNode next){
            this.val = val;
            this.next = next;
        }
    }
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> {return x.val - y.val;});

        for(ListNode head: lists){
            ListNode temp = head;
            while(temp != null){
                Pair pair = new Pair(temp.val,temp);
                pq.add(pair);
                temp = temp.next;
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode start = dummy;
        while(pq.size() > 0){
            dummy.next = pq.poll().next;
            dummy = dummy.next;
        }
        dummy.next = null;
        return start.next;
    }
}