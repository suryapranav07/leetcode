class Solution:
    def smallestNumber(self, n: int, t: int) -> int:
        while True:
            num=n
            rem=0
            prod=1
            if num==0:
                prod=0
            else:
                while num>0:
                  rem=num%10
                  prod*=rem
                  num//=10
            if prod%t==0:
                return n
            n+=1
 
