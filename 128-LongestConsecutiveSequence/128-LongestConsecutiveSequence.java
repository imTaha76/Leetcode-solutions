// Last updated: 12/18/2026, 12:40:25 PM
1class Solution {
2    public int longestConsecutive(int[] nums) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4
5        //filling the hashmap
6        for(int i : nums){
7            map.put(i,1);
8        }
9
10        //checking the sequence
11        int currSequenceNumber;
12        int sequence = 1;
13        int ans = 0;
14
15        for(int i : map.keySet()){
16            if(!map.containsKey(i - 1)){
17                currSequenceNumber = i;
18                sequence = 1;
19
20                while(map.containsKey(currSequenceNumber + 1)){
21                    currSequenceNumber += 1;
22                    sequence = sequence + 1;
23                }
24
25                ans = Math.max(ans, sequence);
26            }
27        }
28        return ans;
29    }
30}