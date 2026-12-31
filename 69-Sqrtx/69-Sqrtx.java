// Last updated: 12/31/2026, 4:34:07 PM
class Solution {
    public int mySqrt(int x) {
        
       if(x == 1){
        return 1;
       }
       if(x == 0){
        return 0;
       }
       int ans = 0;

       int start = 1;
       int end = x/2;
       while (start <= end){
        int mid = start + (end - start)/2;
        if(mid == x/mid){
         return mid;
        }
        if(mid  > x/mid){
            end = mid - 1;
        }
        if(mid < x/mid){
            ans = mid;
            start = mid + 1;
        }
       }
       return ans;
    }
}