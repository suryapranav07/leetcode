class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        '''substrings=[]
        for i in range(len(s)):
          for j in range(i+1,len(s)+1):
              substrings.append(s[i:j])
        max1=0
        for i in substrings:
            if len(i)==len(set(i)):
                length=len(i)
                max1=max(length,max1)
        return max1'''
        seen=set()
        left=0
        max1=0
        for right in range(len(s)):
            while s[right] in seen:
                seen.remove(s[left])
                left+=1
            seen.add(s[right])
            max1 = max(max1,right-left+1)
        return max1
