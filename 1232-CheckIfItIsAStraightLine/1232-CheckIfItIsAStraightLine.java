// Last updated: 12/31/2026, 4:32:08 PM
class Solution {
    static double slope(int[] p1 , int[] p2 ){
        if(p1[0] - p2[0] == 0){
            return 23.0;
        }
        double s = (double)(p2[1] - p1[1]) / (p2[0] - p1[0]);
        return s;
    }
    public boolean checkStraightLine(int[][] coordinates) {
       
        boolean ans = false;
        int i = 0;
        int j = coordinates.length-1;
        if(j+1 <=2){
            return true;
        }
        

        while((i+2) <= j){
            if(slope(coordinates[i] , coordinates[i+1]) == slope(coordinates[i+1] , coordinates[i+2])){
                ans = true;
                i++;
                

            }
            else{
                return false;
            }
        }
        return ans;

    }
}