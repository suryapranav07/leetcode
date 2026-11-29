class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int ts=0;
        int ct=0;
        int ss=0;
        for(int i=0;i<gas.length;i++){
            int ng=gas[i]-cost[i];
            ts+=ng;
            ct+=ng;
            if(ct<0){
                ss=i+1;
                ct=0;
            }
        }
        return ts>=0?ss:-1;
    }
}
