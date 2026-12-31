// Last updated: 12/31/2026, 4:33:39 PM
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        Set<ListNode> lol = new HashSet<>();
        while(headA!=null){
            lol.add(headA);
            headA = headA.next;
        }
        while(headB!=null){
            if(!lol.contains(headB)){
                lol.add(headB);
                headB = headB.next;
            }
            else{
                return headB;
            }
        }
        return null;
    }
}