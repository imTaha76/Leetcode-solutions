// Last updated: 12/31/2026, 4:32:00 PM
class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> map = new HashMap<>();
        for(String str : arr){
            if(!map.containsKey(str)){
                map.put(str , 1);
            }
            else{
                map.put(str,map.get(str)+1);
            }
        }
        int ptr = 0 ;
        StringBuilder ans = new StringBuilder("");
        for(String str : arr){
            if(map.get(str) == 1){
                ptr++;
            if(ptr == k){
                ans.append(str);
            }
            }
        
        }
        return ans.toString();

    }
}