int countDigits(int num) {
    int n=num,rem,count=0;
    while(n!=0){
        rem=n%10;
        if(num%rem==0){
            count+=1;
        }
        n=n/10;
    }
    return count;
}
