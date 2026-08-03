double angleClock(int hour, int minutes) {
    double mangle=minutes*6.0;
    double hangle=(hour%12)*30+minutes*0.5;
    double diff=fabs(hangle-mangle);
    return fmin(diff,360.0-diff);
}
