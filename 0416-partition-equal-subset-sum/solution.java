class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int n:nums){
            sum+=n;
        }
        if(sum%2!=0){
            return false;
        }
        int t=sum/2;
        boolean[] dp=new boolean[t+1];
        dp[0]=true;
        for(int n:nums){
            for(int i=t;i>=n;i--){
                if(dp[i-n]){
                    dp[i]=true;
                }
            }
            if(dp[t]){
                return true;
            }
        }
        return dp[t];
    }
}
