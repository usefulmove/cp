class Solution {
    fun subArrayRanges(nums: IntArray): Long {
        var smallest: Int
        var largest: Int
        var sum: Long = 0L
        for (i in nums.indices) {
            smallest = nums[i]
            largest = nums[i]
            for (j in i..nums.lastIndex) {
                if (smallest > nums[j]) smallest = nums[j]
                if (largest < nums[j]) largest = nums[j]
                sum += largest - smallest
            }
        }
        return sum
    }
}
