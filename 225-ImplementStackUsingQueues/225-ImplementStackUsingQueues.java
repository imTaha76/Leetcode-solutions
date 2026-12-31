// Last updated: 12/31/2026, 4:33:15 PM
class MyStack {
    Queue<Integer> q = new LinkedList<>();
    public MyStack() {

    }
    
    public void push(int x) {
        q.offer(x);
        int size = q.size();
        for(int i = 0; i<size-1;i++){
            q.offer(q.poll());
        }
    }
    
    public int pop() {
        int x = q.poll();
        return x;
    }
    
    public int top() {
        int k = q.peek();
        return k;
    }
    
    public boolean empty() {
        if(q.size() == 0){
            return true;
        }
        else{
            return false;
        }
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */