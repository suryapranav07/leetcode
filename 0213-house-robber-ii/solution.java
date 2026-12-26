class Solution {
    private int rob1(int[] nums,int start,int end){
        int p1=0;
        int p2=0;
        for(int i=start;i<=end;i++){
            int temp=Math.max(p1,p2+nums[i]);
            p2=p1;
            p1=temp;
        }
        return p1;
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        return Math.max(rob1(nums,0,n-2),rob1(nums,1,n-1));
    }
}
