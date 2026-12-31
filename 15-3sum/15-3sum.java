// Last updated: 12/31/2026, 4:34:47 PM
import java.util.Arrays;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        int n = nums.length;
        Arrays.sort(nums);
        // int i = 0;
        for(int i = 0; i < n-2; i++){

        int j = i+1;
        int k = n-1;
        while(j<k){
            if(nums[i] + nums [j] + nums[k] == 0){
                ArrayList<Integer> ans = new ArrayList<>();
                ans.add(nums[i]);
                ans.add(nums[j]);
                ans.add(nums[k]);
                Collections.sort(ans);
                result.add(ans);
                j++;
                k--;
            }
            else if(nums[i] + nums [j] + nums[k] < 0){
                // if(j == k){
                //     i++;
                //     j = i+1;
                //     k = n-1;
                // }
                j++;
            }
            else{
                k--;
            }

        }
        }
        return new ArrayList(result);

    }
}