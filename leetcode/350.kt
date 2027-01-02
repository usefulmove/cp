class Solution {
    fun intersect(nums1: IntArray, nums2: IntArray): IntArray {
        fun loop(
            ns: List<Int> = nums1.toList(),
            ms: List<Int> = nums2.toList(),
            intersection: List<Int> = listOf(),
        ): IntArray {
            if (ns.isEmpty())
                return intersection.toIntArray()

            val n = ns.first()

            if (n in ms)
                return loop(ns.drop(1), ms - n, intersection + n)

            return loop(ns.drop(1), ms, intersection)
        }

        return loop()
    }
}
