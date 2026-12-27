class Solution {
    fun majorityElement(nums: IntArray): Int =
        nums.sorted()[nums.size / 2]
}
