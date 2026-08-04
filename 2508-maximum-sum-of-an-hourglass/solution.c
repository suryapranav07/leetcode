int maxSum(int** grid, int gridSize, int* gridColSize) {
    int sum;
    int max=INT_MIN;
    for(int i=0;i<gridSize-2;i++) {
        for(int j=0;j<gridColSize[0]-2;j++) {
            sum=grid[i][j]+grid[i][j+1]+grid[i][j+2]
                    + grid[i+1][j+1]
                    + grid[i+2][j]+grid[i+2][j+1]+grid[i+2][j+2];
            if(max<sum){
                max=sum;
            }
        }
    }

    return max;
}
