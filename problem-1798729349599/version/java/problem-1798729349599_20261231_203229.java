// Last updated: 12/31/2026, 8:32:29 PM
1class RecentCounter {
2
3    Queue<Integer> queue;
4
5    public RecentCounter() {
6        queue = new ArrayDeque<>();
7    }
8    
9    public int ping(int t) {
10        queue.offer(t);
11        while(queue.peek() < t - 3000){
12            queue.poll();
13        }
14        return queue.size();
15    }
16}
17
18/**
19 * Your RecentCounter object will be instantiated and called as such:
20 * RecentCounter obj = new RecentCounter();
21 * int param_1 = obj.ping(t);
22 */