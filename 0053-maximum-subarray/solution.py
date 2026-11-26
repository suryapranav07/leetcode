class Solution:
    def maxSubArray(self, nums: list[int]) -> int:
        max1,sum1=nums[0],nums[0]
        for i in range(1,len(nums)):
            sum1=max(nums[i],sum1+nums[i])
            max1=max(max1,sum1)
        return max1
