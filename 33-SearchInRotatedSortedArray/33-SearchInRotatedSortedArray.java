// Last updated: 12/31/2026, 4:34:32 PM
class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivotidx = 0;
        for(int i = 0 ; i<n ; i++){
            if( i+1 < n && nums[i] > nums[i+1]){
               pivotidx = i+1;
            }
        }
        if(pivotidx == 0){
            if(target == nums[0]){
                return 0;
            }
            
        }
        int s;
        int e;
        if(pivotidx == 0) {
         s = 0;
         e = n-1;

        }
        else if(target < nums[0]){
            s = pivotidx;
            e = n-1;
        }
        else{
           s = 0;
           e = pivotidx-1; 
        }
        while (s <=e){
            int mid = s + (e-s)/2;
            if(nums[mid] == target){
                return mid;
            }
            if(nums[mid] < target ){
                s = mid+1;
            }
            else{
                e = mid-1;
            }
           
        }
        

    return -1;
    }
}