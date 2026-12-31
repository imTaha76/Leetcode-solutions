// Last updated: 12/31/2026, 4:34:19 PM
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        int m = matrix.length;
        int n = matrix[0].length;

        int startingrow = 0;
        int endingrow = m - 1;
        int startingcol = 0;
        int endingcol = n - 1;

        while (startingrow <= endingrow && startingcol <= endingcol) {

            // Left -> Right
            for (int col = startingcol; col <= endingcol; col++) {
                result.add(matrix[startingrow][col]);
            }
            startingrow++;

            // Top -> Bottom
            for (int row = startingrow; row <= endingrow; row++) {
                result.add(matrix[row][endingcol]);
            }
            endingcol--;

            // Right -> Left
            if (startingrow <= endingrow) {
                for (int col = endingcol; col >= startingcol; col--) {
                    result.add(matrix[endingrow][col]);
                }
                endingrow--;
            }

            // Bottom -> Top
            if (startingcol <= endingcol) {
                for (int row = endingrow; row >= startingrow; row--) {
                    result.add(matrix[row][startingcol]);
                }
                startingcol++;
            }
        }

        return result;
    }
}