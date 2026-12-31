// Last updated: 12/31/2026, 4:33:45 PM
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
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        HashSet<ListNode> visited = new HashSet<>();
        


        while(slow!=fast){
            if(fast == null || slow == null){
                return null;
            }
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode temp = head;
        while(temp!=null){
            if(visited.contains(temp)){
                return temp;
            }
            else{
                visited.add(temp);
                temp = temp.next;
            }
        }
        
        return temp;
    }
}