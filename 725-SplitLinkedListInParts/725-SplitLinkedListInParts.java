// Last updated: 12/31/2026, 4:32:37 PM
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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] ans = new ListNode[k];
        int index = 0;
        ListNode temp = head;
        int size = 0;
        while(temp!=null){
            size++;
            temp = temp.next;
        }

        int basesize = size/k;
        int extranode = size % k;

        ListNode prev = null;
        ListNode curr = head;

        for(int part =0; part<k;part++){
            if(curr == null){
                ans[index] = curr;
                continue;
            }
            int width = basesize +( extranode>0?1:0);
            extranode--;
            ans[index] = curr;
            index++;
            for(int i = 1; i<=width;i++){
                prev = curr;
                curr = curr.next;
                }
            prev.next = null;
            prev = null;
        }
        return ans;

    }
}