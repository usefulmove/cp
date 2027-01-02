class Solution:
    def intersect(self, nums1: List[int], nums2: List[int]) -> List[int]:
        pool = nums2
        out = []

        for a in nums1:
            if a in nums2:
                out.append(a)
                pool.remove(a)

        return out
