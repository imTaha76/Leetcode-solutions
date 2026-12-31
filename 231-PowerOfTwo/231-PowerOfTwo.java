// Last updated: 12/31/2026, 4:33:13 PM
class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n==1){
            return true;
        }
        int num = 0;
        int i = 1;
        while(i>0){
          if(Math.pow(2,i)==n){
            return true;
          }
          if(n<Math.pow(2,i)){
            return false;
          }
          i++;
        }
        return false;
    }
}