// Last updated: 12/31/2026, 4:31:54 PM
class Solution {
    public long zeroFilledSubarray(int[] nums) {
        int n = nums.length;
        int count = 0;
        long sum = 0;
        for(int j =0; j<n;j++){
            if(nums[j] == 0){
              count++;
              sum = sum + count;  
            }
            else{
                count = 0;
            }
        }
        return sum;
    }
}