/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* constructRectangle(int area, int* returnSize) {
    *returnSize=2;
    static int ans[2];
    int x=(int)sqrt(area);
    while(area%x!=0) {
        x--;
    }
    ans[0]=area/x; 
    ans[1]=x;        

    return ans;
    
}
