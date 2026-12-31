// Last updated: 12/31/2026, 4:32:04 PM
class Solution {
    public int findCenter(int[][] edges) {
        int size = edges.length + 1;
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0; i<edges.length; i++){
            for(int j = 0; j<edges[i].length; j++){
                if(map.containsKey(edges[i][j])){
                    map.put(edges[i][j],map.get(edges[i][j])+1);
                }
                else{
                    map.put(edges[i][j],1);
                }
            }
        }
        for(int i :map.keySet()){
            if(map.get(i) == size-1){
                return i;
            }
        }
        return 0;
    }
}