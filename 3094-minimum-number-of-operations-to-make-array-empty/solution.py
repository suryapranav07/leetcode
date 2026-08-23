class Solution:
    def minOperations(self, nums: List[int]) -> int:
        ans=0
        for f in Counter(nums).values():
            if f==1:
                return -1
            ans+=(f+2)//3
        return ans
