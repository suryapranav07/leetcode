class Solution:
    def closestDivisors(self, num: int) -> list[int]:
        n=num+1
        i=int(n**0.5)
        while n%i!=0:
            i-=1
        a=[i,n//i]
        n=num+2
        i=int(n**0.5)
        while n%i!=0:
            i-=1

        b = [i,n//i]
        if b[1]-b[0]<a[1]-a[0]:
            return b
        return a

