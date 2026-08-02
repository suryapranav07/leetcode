int minCostSetTime(int startAt, int moveCost, int pushCost, int targetSeconds) {
    int ans=1000000000;
    int min[2]={targetSeconds/60,targetSeconds%60};
    for(int i=0;i<2;i++){
        int mins=min[0]-i;
        int secs=min[1]+i*60;

        if(mins<0 || mins>99 || secs>99){
            continue;
        }
        int num=mins*100+secs;
        int digits[4];
        int len=0;

        if(num==0){
            digits[len++]=0;
        }
        else{
            while(num>0){
                digits[len++]=num%10;
                num/=10;
            }
            for(int j=0;j<len/2;j++){
                int temp=digits[j];
                digits[j]=digits[len-1-j];
                digits[len-1-j]=temp;
            }
        }
        int curr=startAt;
        int cost=0;

        for(int j=0;j<len;j++){
            if(digits[j]!=curr){
                cost+=moveCost;
                curr=digits[j];
            }
            cost+=pushCost;
        }
        if(cost<ans){
            ans=cost;
        }
    }
    return ans;
}
