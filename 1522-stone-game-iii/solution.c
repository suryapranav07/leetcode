char* stoneGameIII(int* stoneValue, int stoneValueSize) {
    int c1=0;
    int c2=0;
    int c3=0;
    int total=0;

    for(int i=stoneValueSize-1;i>=0;i--){
        total+=stoneValue[i];

        int min=c1;
        if(c2<min){
            min=c2;
        }
        if(c3<min){
            min=c3;
        }
        int curr=total-min;
        c3=c2;
        c2=c1;c1=curr;
    }
    int win=total-c1;
    if(c1>win){
        return "Alice";
    }
    if(c1<win){
        return "Bob";
    }
    return "Tie";
}
