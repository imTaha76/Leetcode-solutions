// Last updated: 12/31/2026, 4:33:52 PM
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        Set<ListNode> data = new HashSet<>();
        ListNode curr = head;
        while(curr != null){
            if(!data.contains(curr.next)){

            data.add(curr.next);
            curr = curr.next;
            }
            else{
                return true;
            }
        }
        return false;
 
    }
}