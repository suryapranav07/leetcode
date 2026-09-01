class Solution:
    def maximumWealth(self, accounts: List[List[int]]) -> int:
        '''m=len(accounts)
        n=len(accounts[0])
        max=0
        for i in range(m):
            sum=0
            for j in range(n):
                sum=sum+accounts[i][j]
            if sum>max:
                max=sum
        return max'''
        maxw=0
        for i in accounts:
            w=sum(i)
            maxw=max(maxw,w)
        return maxw
