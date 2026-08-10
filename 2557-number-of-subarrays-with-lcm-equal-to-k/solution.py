class Solution:
    def subarrayLCM(self, nums: List[int], k: int) -> int:
        #subarrays = [nums[i:j] for i in range(len(nums)) for j in range(i+1, len(nums)+1)]
        count=0
        for i in range(len(nums)):
            lcm=1
            for j in range(i,len(nums)):
                if k%nums[j]!=0:
                    break
                lcm=(lcm*nums[j])//gcd(lcm,nums[j])
                if lcm==k:
                  count+=1
                if lcm>k:
                  break
        return count
