class Solution:
    def findPrimePairs(self, n: int) -> List[List[int]]:
        isprime=[True]*(n+1)
        isprime[0]=isprime[1]=False

        for i in range(2,int(n**0.5)+1):
            if isprime[i]:
                for j in range(i*i,n+1,i):
                    isprime[j]=False
        res=[]
        for x in range(2,n//2+1):
            y=n-x
            if isprime[x] and isprime[y]:
                res.append([x,y])
        return res
