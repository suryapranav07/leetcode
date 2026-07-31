int alternateDigitSum(int n) {
    int digits[10];
    int count=0,i,sum=0;
    while(n>0){
        digits[count++]=n%10;
        n=n/10;;
    }
    int sign=1;
    for(i=count-1;i>=0;i--){
        sum+=sign*digits[i];
        sign=-sign;
    }
    return sum;
}
