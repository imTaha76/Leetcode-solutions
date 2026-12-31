// Last updated: 12/31/2026, 4:32:13 PM
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n = arr.length;
        boolean result = false;
        HashMap<Integer , Integer> count = new HashMap<>();
        for(int i = 0; i < n ; i++){
            if(count.get(arr[i]) == null){
                count.put(arr[i] , 1);
            }
            else{
                count.put(arr[i] , count.get(arr[i])+ 1);
            }
        }
        ArrayList<Integer> values = new ArrayList<>(count.values());
        HashSet<Integer> set = new HashSet<>();
        for(int num : values){
            if(set.contains(num)){
                return false;
            }
             set.add(num);

        }
           return true;
    }
}