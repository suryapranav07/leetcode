int busyStudent(int* startTime, int startTimeSize, int* endTime, int endTimeSize, int queryTime) {
    int count=0;
    for(int i=0;i<startTimeSize;i++){
        for(int j=startTime[i];j<=endTime[i];j++){
            if(queryTime==j){
                count++;
            }
        }
    }
    return count;
}
