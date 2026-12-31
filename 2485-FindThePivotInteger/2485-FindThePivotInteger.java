// Last updated: 12/31/2026, 4:31:51 PM
class Solution {
    public int pivotInteger(int n) {
        int[] nums = new int[n];
        for(int i = 0; i <n;i++){
            nums[i] = i+1;
        }
        int l = nums.length;
        int j = 0;
        int leftsum = 0;
        int rightsum = 0;
        int ans = -1;
        while(j<n){
            if(n==1){
                ans =1;
            }
            if(j == 0){
                leftsum = nums[0];
                rightsum = l*(l+1) / 2 - nums[0];
                j++;
            }
            else{
                leftsum = j*(j+1)/2;
                rightsum = l*(l+1)/2 - leftsum - nums[j];
                if(leftsum == rightsum){
                    ans = j+1;
                    break;
                }
                j++;
            }
        }
        return ans;

    }
}