class Solution {
    public int longestPalindrome(String s) {
        int[] f=new int[128];
        for(char c:s.toCharArray()){
            f[c]++;
        }
        int length=0;
        boolean odd=false;
        for(int count:f){
            if(count%2==0){
                length+=count;
            }
            else{
                length+=count-1;
                odd=true;
            }
        }
        if(odd){
            return length+1;
        }else{
            return length;
        }
    }
}
