int countBeautifulPairs(int* nums, int numsSize) {
    int count=0;
    for(int i=0;i<numsSize;i++){
        int x=nums[i];
        while(x>=10){
            x/=10;
        }
        int first=x;
        for(int j=i+1;j<numsSize;j++){
            int last=nums[j]%10;
            int a=first;
            int b=last;
            while(b!=0){
                int temp=b;
                b=a%b;
                a=temp;
            }
            if(a==1){
                count+=1;
            }
        }
    }
    return count;
}
