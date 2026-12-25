class Solution(object):
    def majorityElement(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        map = {}
        for i in range (len(nums)):
            map[nums[i]] = map.get(nums[i],0) + 1
        for i in range (len(nums)):  
            if map.get(nums[i]) > (len(nums))//2:
                return nums[i]
        return -1
        