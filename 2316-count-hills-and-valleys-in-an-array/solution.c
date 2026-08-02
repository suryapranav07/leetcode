int countHillValley(int* nums, int numsSize) {
    int ans=0;
    for(int i=1;i<numsSize-1;i++){
        if(nums[i]==nums[i-1]){
            continue;
        }
        int l=i-1;
        while(l>=0 && nums[l]==nums[i]){
            l--;
        }
        int r=i+1;
        while(r<numsSize && nums[r]==nums[i]){
            r++;
        }
        if(l>=0 && r<numsSize){
            if(nums[i]>nums[l] && nums[i]>nums[r]){
                ans++;
            }
            else if(nums[i]<nums[l] && nums[i]<nums[r]){
                ans++;
            }
        }
    }
    return ans;
}
