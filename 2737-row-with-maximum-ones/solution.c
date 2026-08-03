/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* rowAndMaximumOnes(int** mat, int matSize, int* matColSize, int* returnSize) {
    int count;
    int maxrows=0;
    int maxones=0;
    *returnSize=2;
    int* res=(int*)malloc(2*sizeof(int*));
    for(int i=0;i<matSize;i++){
        count=0;
        for(int j=0;j<matColSize[i];j++){
            if(mat[i][j]==1){
                count++;
            }
        }
        if(count>maxones){
            maxones=count;
            maxrows=i;
        }
    }
    res[0]=maxrows;
    res[1]=maxones;
    return res;
}
