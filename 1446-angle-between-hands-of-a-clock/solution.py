class Solution:
    def angleClock(self, hour: int, minutes: int) -> float:
        mangle=minutes*6.0
        hangle=(hour%12)*30+minutes*0.5
        diff=abs(hangle-mangle)
        return min(diff,360.0-diff)
