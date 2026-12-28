class Solution {
    private int count=0;
    private void backtrack(int row, int n, boolean[] cols, boolean[] diag1, boolean[] diag2){
        if(row==n){
            count++;
            return;
        }
        for(int i=0;i<n;i++){
            int d1=row-i+n-1;
            int d2=row+i;
            if(cols[i]||diag1[d1]||diag2[d2]){
                continue;
            }
            cols[i]=diag1[d1]=diag2[d2]=true;
            backtrack(row+1,n,cols,diag1,diag2);
            cols[i]=diag1[d1]=diag2[d2]=false;
        }
    }
    public int totalNQueens(int n) {
        boolean[] cols=new boolean[n];
        boolean[] diag1=new boolean[2*n-1];
        boolean[] diag2=new boolean[2*n-1];
        backtrack(0,n,cols,diag1,diag2);
        return count;
    }
}
