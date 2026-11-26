class Solution {
    public int superPow(int a,int[] b) {
        int result=1;
        a=a%1337;
        for(int i=0;i<b.length;i++){
            result=power(result,10)*power(a,b[i])%1337;
        }
        return result;
    }
    public int power(int a,int b) {
        int result=1;
        a=a%1337;
        while(b>0){
            if(b%2==1){
                result=(result*a)%1337;
            }
            a=(a*a)%1337;
            b=b/2;
        }
        return result;
    }
}
