class Solution {
    fun smallerNumbersThanCurrent(nums: IntArray): IntArray =
        nums
            .map { n -> nums.count { it < n } }
            .toIntArray()
}
