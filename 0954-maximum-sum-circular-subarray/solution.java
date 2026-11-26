class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalsum=0;
        int max=nums[0];
        int cmax=0;
        int min=nums[0];
        int cmin=0;
        for(int i=0;i<nums.length;i++){
            cmax=Math.max(nums[i],cmax+nums[i]);
            max=Math.max(max,cmax);
            cmin=Math.min(nums[i],cmin+nums[i]);
            min=Math.min(min,cmin);
            totalsum+=nums[i];
        }
        if(max<0){
            return max;
        }
        return Math.max(max,totalsum-min);
    }
}
