// Last updated: 12/31/2026, 4:31:45 PM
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
    //reversing a LL
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null){
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }

    public ListNode doubleIt(ListNode head) {
        //1.Reversing the LL
        head = reverse(head);

        //2. Doubling the number
        ListNode temp = head;
        ListNode prev = null;
        int carry = 0;
        while(temp!=null){
            int sum = temp.val + temp.val + carry;
            int digit = sum%10;
            temp.val = digit;
            carry = sum/10;
            prev = temp;
            temp = temp.next;
            
        }
        if(temp == null && carry!=0){
            prev.next = new ListNode(carry);
        }

        //3. Reversing the LL
        head = reverse(head);
        return head;


    }
}