class Solution:
    def findMissingElements(self, nums: List[int]) -> List[int]:
        max1=max(nums)
        min1=min(nums)
        res=[]
        for i in range(min1,max1+1):
            if i not in nums:
                res.append(i)
        return res
