// Last updated: 12/31/2026, 4:31:58 PM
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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ArrayList<Integer> points = new ArrayList();
        ListNode temp = head;

        int size = 0;
        while(temp!=null){
            size++;
            temp = temp.next;
        }
        if(size<=2){
            return new int[]{-1,-1};
        }

        ListNode prev = head;
        int counter = 2;
        while(prev!= null && prev.next!=null && prev.next.next!=null){
            ListNode curr = prev.next;
            ListNode next = curr.next;
            //Condition for Minima
            if(prev.val>curr.val && curr.val < next.val){
                points.add(counter);
                prev = prev.next;
                counter++;
            }
            //Condition for Maxima
            else if(prev.val<curr.val && curr.val > next.val){
                points.add(counter);
                prev = prev.next;
                counter++;
            }
            else{
                prev = prev.next;
                counter++;
            }

        }
        if(points.size()<=1){
            return new int[]{-1,-1};
        }
        int mindistance = Integer.MAX_VALUE;
        for(int i=0; i<points.size()-1 ; i++){
            mindistance = Math.min(mindistance , (points.get(i+1) - points.get(i)));
        }
        int maxdistance = points.get(points.size() - 1) - points.get(0) ;
        return new int[]{mindistance, maxdistance};

    }
}