int romanToInt(char* s) {
    int val[256]={0};

    val['I']=1;
    val['V']=5;
    val['X']=10;
    val['L']=50;
    val['C']=100;
    val['D']=500;
    val['M']=1000;
    int result=0;
    for(int i=0;s[i]!='\0';i++){
        if(val[s[i]]<val[s[i+1]])
            result-=val[s[i]];
        else
            result+=val[s[i]];
    }
    return result;
}
