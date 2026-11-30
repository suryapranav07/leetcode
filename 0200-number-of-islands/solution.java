class Solution {
    private void dfs(char[][] grid,int m, int n){
        int rows=grid.length;
        int cols=grid[0].length;
        if(m<0 || n<0 || m>=rows || n>=cols || grid[m][n]=='0'){
            return;
        }
        grid[m][n]='0';
        dfs(grid,m-1,n);
        dfs(grid,m+1,n);
        dfs(grid,m,n-1);
        dfs(grid,m,n+1);
    }
    public int numIslands(char[][] grid) {
        if(grid==null||grid.length==0){
            return 0;
        }
        int c=0;
        int rows=grid.length;
        int cols=grid[0].length;
        for(int m=0;m<rows;m++){
            for(int n=0;n<cols;n++){
                if(grid[m][n]=='1'){
                    c++;
                    dfs(grid,m,n);
                }
            }
        }
        return c;
    }
}
