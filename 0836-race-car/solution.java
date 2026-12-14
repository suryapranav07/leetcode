class Solution {
    public int racecar(int target) {
        int[] dp=new int[target+1];
        for(int i=1;i<=target;i++){
            int k=32-Integer.numberOfLeadingZeros(i);
            if((1<<k)-1==i){
                dp[i]=k;
                continue;
            }
            dp[i]=k+1+dp[(1<<k)-1-i];
            int d=(1<<(k-1))-1;
            for(int j=0;j<k-1;j++){
                int b=(1<<j)-1;
                int r=i-d+b;
                dp[i]=Math.min(dp[i],(k-1)+1+j+1+dp[r]);
            }
        }
        return dp[target];
    }
}
