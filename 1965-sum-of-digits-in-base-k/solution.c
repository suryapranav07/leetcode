int sumBase(int n, int k) {
    int res[50],num=n,i,c=0,sum=0;
    while(num>0){
        res[c++]=num%k;
        num/=k;
    }
    for(i=0;i<c;i++){
        sum+=res[i];
    }
    return sum;
}
