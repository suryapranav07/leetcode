

int distanceBetweenBusStops(int* distance, int distanceSize, int start, int destination){
    if(start>destination){
        int temp=start;
        start=destination;
        destination=temp;
    }
    int clockwise=0;
    int total=0;
    for(int i=0;i<distanceSize;i++){
        total+=distance[i];
    }    
    for(int i=start;i<destination;i++){
        clockwise+=distance[i];   
    }
    return (clockwise<(total-clockwise)) ? clockwise:(total-clockwise);
}
