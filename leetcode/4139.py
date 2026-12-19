class Solution:
    def longestGoodSubsequence(self, nums: list[int]) -> int:
        return len(nums) // 2 + (len(nums) & 1)
