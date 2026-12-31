// Last updated: 12/31/2026, 4:34:37 PM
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
    public ListNode swapPairs(ListNode head) {
        ListNode temp = head;
        int size = 0;

        while (temp != null) {
            size++;
            temp = temp.next;
        }

        int noOfpairsswap = size / 2;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode Temp = head;

        for (int i = 0; i < noOfpairsswap; i++) {
            ListNode nextNode = Temp.next;

            // Swap the pair
            Temp.next = nextNode.next;
            nextNode.next = Temp;
            prev.next = nextNode;

            // Move to the next pair
            prev = Temp;
            Temp = Temp.next;
        }

        return dummy.next;
    }
}
