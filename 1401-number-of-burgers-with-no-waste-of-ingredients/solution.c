/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* numOfBurgers(int tomatoSlices, int cheeseSlices, int* returnSize) {
    static int arr[2];
    int jumbo=(tomatoSlices - cheeseSlices*2)/2;
    int small=cheeseSlices - jumbo;
    if(tomatoSlices%2!=0 || jumbo<0 || small<0){
        *returnSize=0;
        return arr;
    }
    arr[0]=jumbo;
    arr[1]=small;
    *returnSize=2;
    return arr;
}
