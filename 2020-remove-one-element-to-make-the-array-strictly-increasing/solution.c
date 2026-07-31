bool canBeIncreasing(int* nums, int numsSize) {
    int rem=0;
    for(int i=0;i<numsSize-1;i++){
        if(nums[i]>=nums[i+1]){
            rem++;
            if(rem>1){
            return false;
            }
            if(i>0 && nums[i-1]>=nums[i+1]){
               nums[i+1]=nums[i];
            }
        }
    }
    return true;
}
