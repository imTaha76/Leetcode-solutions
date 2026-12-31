// Last updated: 12/31/2026, 4:32:20 PM
class Solution {
    public int longestOnes(int[] nums, int k) {
        int zeros_fliped = 0;
        int max_so_far = 0;
        int start = 0;
        for(int end = 0; end<nums.length; end++){
            if(nums[end] == 0){
                zeros_fliped++;
            }
            while(zeros_fliped>k){
                if(nums[start] == 0){
                    zeros_fliped--;
                }
                start++;
            }
            max_so_far = Math.max(max_so_far , end-start+1);

        }
        return max_so_far;
    }
}