class Solution {
    fun maxProduct(nums: IntArray): Long =
        nums
            .sortedByDescending { abs(it) }
            .slice(0..1)
            .fold(100_000L)
                { acc, n -> acc * abs(n.toLong()) }
}
