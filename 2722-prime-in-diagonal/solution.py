class Solution(object):
    def diagonalPrime(self, nums):
        """
        :type nums: List[List[int]]
        :rtype: int
        """
        largeprime=0
        for i in range(len(nums)):
            a=nums[i][i]
            if a>1:
                prime=True
                for j  in range(2,int(a**0.5)+1):
                    if a%j==0:
                        prime=False
                        break
                if prime:
                    largeprime=max(largeprime,a)
            b=nums[i][len(nums)-i-1]
            if b>1:
                prime=True
                for j  in range(2,int(b**0.5)+1):
                    if b%j==0:
                        prime=False
                        break
                if prime:
                    largeprime=max(largeprime,b)
        return largeprime
