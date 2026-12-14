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
        if (head == null || head.next == null) return;

        // Step 1: Find middle
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) { // fixed order
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse second half
        ListNode second = slow.next; // keep start of second half
        slow.next = null; // break into two lists
        ListNode prev = null;
        ListNode next = null;
        while (second != null) {
            next = second.next;
            second.next = prev;
            prev = second;
            second = next;
        }
        ListNode secondHalf = prev; // reversed half head

        // Step 3: Merge two halves
        ListNode first = head;
        while (secondHalf != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = secondHalf.next;
            first.next = secondHalf;
            secondHalf.next = tmp1;
            first = tmp1;
            secondHalf = tmp2;
        }

        head = first;
    }
}
