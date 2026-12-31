// Last updated: 12/31/2026, 4:32:56 PM
class Solution {
    static boolean solve(int num , int i){
        if(Math.pow(3,i) == num){
            return true;
        }
        i++;
        if(Math.pow(3,i) > num){
            return false;
        }
        return solve(num , i);
        
    }
    public boolean isPowerOfThree(int n) {
        int num = n;
        int i = 0;
        boolean ans = solve(num , i);
        return ans;
    }
}