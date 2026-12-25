class Solution(object):
    def missingNumber(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        n = len(nums)
        expsum = n*(n+1)//2
        sum = 0
        for i in range( n):
            sum+=nums[i]
        missnum = expsum - sum
        return missnum
