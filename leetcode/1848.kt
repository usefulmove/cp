class Solution {
    fun getMinDistance(
        nums: IntArray,
        target: Int,
        start: Int,
    ): Int =
        nums
            .withIndex()
            .filter { (i, n) -> n == target }
            .map { (i, n) -> abs(start - i) }
            .min() 
}
