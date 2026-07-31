int totalMoney(int n) {
    int amount=0;
    int monday=1;
    int day;

    while(n>0){
        for(day=0;day<7 && n>0;day++){
            amount=amount+monday+day;
            n--;
        }
        monday++;
    }
    return amount;
}
