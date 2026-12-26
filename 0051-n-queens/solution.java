class Solution {
    private void backtrack(int row, int n, char[][] board, boolean[] cols,
                        boolean[] diag1, boolean[] diag2, List<List<String>> res) {
        if (row == n) {
            List<String> snapshot = new ArrayList<>();
            for (char[] r : board) {
                snapshot.add(new String(r));
            }
            res.add(snapshot);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;
            if (cols[col] || diag1[d1] || diag2[d2]) continue;
            board[row][col] = 'Q';
            cols[col] = diag1[d1] = diag2[d2] = true;
            backtrack(row + 1, n, board, cols, diag1, diag2, res);
            board[row][col] = '.';
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res=new ArrayList<>();
        char[][] board=new char[n][n];
        for (char[] row:board){
            Arrays.fill(row,'.');
        }
        boolean[] cols=new boolean[n];
        boolean[] diag1=new boolean[2*n]; 
        boolean[] diag2=new boolean[2*n]; 
        backtrack(0,n,board,cols,diag1,diag2,res);
        return res;
    }
}
