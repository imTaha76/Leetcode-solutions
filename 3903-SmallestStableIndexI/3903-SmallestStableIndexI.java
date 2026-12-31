// Last updated: 12/31/2026, 4:31:40 PM
class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int max = 0;
        int min = Integer.MAX_VALUE;
        int index = Integer.MAX_VALUE;
        int count = 0;
        for(int i = 0;i<nums.length;i++){
            if(max - nums[i] < 0){
                max = nums[i];
            }
            if(i == nums.length-1){
                min = nums[nums.length-1];
            }
            else{
                min = nums[i];
            }
            for(int j = i+1 ; j<n;j++){
                min = Math.min(nums[j] , min);
            }
            if(max - min <= k){
                index = Math.min(index , i);
                count++;
            }
        }
        if(count == 0){
            return -1;
        }else{

        return index;
        }
    }
}