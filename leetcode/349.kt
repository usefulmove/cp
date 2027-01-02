class Solution {
    fun intersection(nums1: IntArray, nums2: IntArray): IntArray =
        nums1
            .intersect(nums2.toSet())
            .toIntArray()
}

/*
class Solution {
    fun intersection(nums1: IntArray, nums2: IntArray): IntArray {
        val n1 = nums1.distinct()
        val n2 = nums2.distinct()
        return n1.filter { it in n2 }.toIntArray()
    }
}
 */
