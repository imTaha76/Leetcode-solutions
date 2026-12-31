// Last updated: 12/31/2026, 4:34:22 PM
class Solution {
    public Boolean isSafe(char[][] board , int row , int col , int n){
        //horizontal
        for(int j =0; j<n; j++){
            if(board[row][j] == 'Q'){
                return false;
            }
        }
        // vertical 
        for(int i =0; i<n; i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //left diagonal
        for(int i = row , j = col; i>=0 && j>=0 ; i--,j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        // right diagonal
        for(int i=row,j = col ; i>=0 && j<n ; i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }
    public void recursion(char[][] board , int row , int n , List<List<String>> ans){
        if(row == n){
            List<String> temp = new ArrayList<>();
            for(int i = 0; i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
        for(int j = 0; j<n ; j++){
            if(isSafe(board , row , j , n)){
                board[row][j] = 'Q';
                recursion(board , row+1 , n , ans);
                board[row][j] = '.';
            }
        }

    }
    public List<List<String>> solveNQueens(int n) {
    
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int k = 0; k<n; k++){
            Arrays.fill(board[k] , '.');
        }

        recursion(board , 0 , n , ans);
        return ans;
    }
}