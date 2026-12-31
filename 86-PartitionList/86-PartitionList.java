// Last updated: 12/31/2026, 4:34:00 PM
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
    public ListNode partition(ListNode head, int x) {
        ListNode lesserhead = new ListNode(-1);
        ListNode largerhead = new ListNode(-1);
        ListNode lessertail = lesserhead;
        ListNode largertail = largerhead;

        ListNode temp = head;
        while(temp!=null){
            if(temp.val<x){
                lessertail.next = temp;
                lessertail = lessertail.next;
                temp = temp.next;
            }
            else{
                largertail.next = temp;
                largertail = largertail.next;
                temp = temp.next;
            }

        } 
            lessertail.next = largerhead.next;
            lesserhead = lesserhead.next;
            largertail.next = null;
            return lesserhead;
    }
}