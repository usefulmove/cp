class Solution {
    fun firstStableIndex(nums: IntArray, k: Int): Int {
        for (i in nums.indices) {
            val start = nums.slice(0..i)
            val end = nums.slice(i..nums.lastIndex)
            if (start.max() - end.min() <= k)
                return i
        }
        return -1
    }
}
