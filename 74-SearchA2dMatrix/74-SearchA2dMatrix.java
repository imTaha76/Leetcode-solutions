// Last updated: 12/31/2026, 4:34:03 PM
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;


        int s = 0;
        int e = m*n - 1;

        while(s<=e){
            int mid = s + (e-s)/2;
            int rowidx = mid/n;
            int colidx = mid % n;

            if(matrix[rowidx][colidx] == target){
                return true;
            }
            if(matrix[rowidx][colidx] > target){
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }



    return false;
    }
}