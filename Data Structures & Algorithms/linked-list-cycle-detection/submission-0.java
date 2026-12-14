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
    public boolean hasCycle(ListNode head) {
        ListNode node = new ListNode(0);
        ListNode next = new ListNode();
        while(head != null){
            if(head.next == node){
                return true;
            }
            next = head.next;
            head.next = node;
            head = next;
        }   
        
        return false;
    }
}
