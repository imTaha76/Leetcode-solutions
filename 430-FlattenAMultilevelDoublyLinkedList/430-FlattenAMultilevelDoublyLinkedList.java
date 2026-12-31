// Last updated: 12/31/2026, 4:32:35 PM
/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    static Node solve(Node head , Node parent , Node child){
        Node next = parent.next;
        parent.next = parent.child;
        Node kid = parent.child;
        child.prev = parent;
        parent.child = null;
        while(child!=null){
            if(child.child!=null){
                Node kiddo = child.child;
                solve(head , child , kiddo);
                child = child.next;
            }
            else{
                if(child.next!=null){
                child = child.next;
                }
                else{
                    child.next = next;
                    if (next != null) {
                        next.prev = child;
                    }
                        break;
                }
            }
        }
        return head;
    }

    public Node flatten(Node head) {
       if(head == null){
        return head;
       } 
       Node temp = head;
       while(temp!=null){
        if(temp.child!=null){
            Node kid = temp.child;
            return solve(head , temp , kid);
        }
        else{
            temp = temp.next;
        }
       }
       return head;
    }
}