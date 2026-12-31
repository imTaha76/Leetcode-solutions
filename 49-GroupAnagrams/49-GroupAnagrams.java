// Last updated: 12/31/2026, 4:34:26 PM
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> map = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();
        for(String s : strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
                map.get(key).add(s);
            }
            else{
                map.get(key).add(s);
            }
        }
        for(List<String> k : map.values()){
            ans.add(k);
        }
        return ans;

    }
}