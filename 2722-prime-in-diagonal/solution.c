int diagonalPrime(int** nums, int numsSize, int* numsColSize) {
    int largeprime=0;
    for(int i=0;i<numsSize;i++){
        int a=nums[i][i];
        if(a>1){
            bool prime=true;
            for(int j=2;j<=(int)(sqrt(a));j++){
                if(a%j==0){
                    prime=false;
                    break;
                }
            }
            if(prime){
                largeprime=largeprime>a ? largeprime:a;
            }
        }
        int b=nums[i][numsSize-i-1];
        if(b>1){
            bool prime=true;
            for(int j=2;j<=(int)(sqrt(b));j++){
                if(b%j==0){
                    prime=false;
                    break;
                }
            }
            if(prime){
                largeprime=largeprime>b ? largeprime:b;
            }
        }
    }
    return largeprime;
}
