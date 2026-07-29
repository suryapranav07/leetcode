char* categorizeBox(int length, int width, int height, int mass) {
    long long volume=1LL*length*width*height;
    int b=(length>=10000 || width>=10000 || height>=10000) || volume>=1000000000;
    int h=mass>=100;
    if(b && h){
        return "Both";
    }else if(b){
        return "Bulky";
    }else if(h){
        return "Heavy";
    }else{
        return "Neither";
    }
    return "NULL";
}
