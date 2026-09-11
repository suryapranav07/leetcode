/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* luckyNumbers(int** matrix, int matrixSize, int* matrixColSize, int* returnSize) {
    int* ans = malloc(matrixSize * sizeof(int));
    *returnSize = 0;
    for (int i = 0; i < matrixSize; i++) {
        int min = matrix[i][0];
        int col = 0;
        for (int j = 1; j < matrixColSize[i]; j++) {
            if (matrix[i][j] < min) {
                min = matrix[i][j];
                col = j;
            }
        }
        int max = matrix[0][col];
        for (int k = 1; k < matrixSize; k++) {
            if (matrix[k][col] > max) {
                max = matrix[k][col];
            }
        }
        if (min == max) {
            ans[*returnSize] = min;
            (*returnSize)++;
        }
    }
    return ans;
}
