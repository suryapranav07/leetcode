int smallestNumber(int n, int t) {
    while(1){
        int num=n,rem=0,prod=1;
        
        while(num>0){
           rem=num%10;
           prod*=rem;
           num/=10;
        }
        if(prod%t==0){
           return n;
        }
        n++;
    }

    return -1;
}
