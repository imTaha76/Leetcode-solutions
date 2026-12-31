// Last updated: 12/31/2026, 4:32:29 PM
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int start = 0;
        int end = n-1;
        int ans = 0;

        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] < arr[mid + 1]){
               
               start = mid + 1;
            }
            if(arr[mid] >= arr[mid + 1]){
                ans = mid;
                end = mid - 1;
            }


        }
        return ans;
    }
}