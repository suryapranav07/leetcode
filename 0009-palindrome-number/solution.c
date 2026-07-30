bool isPalindrome(int x) {
    int rem=0,x1=x;
    long long rev=0;
    if(x<0){
        return false;
    }
    while(x!=0){
        rem=x%10;
        rev=rev*10+rem;
        x/=10;
    }
    return (x1 == rev);
}
