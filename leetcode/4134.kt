class Solution {
    fun simulateArray(nums: IntArray, k: Int): IntArray =
        if (k == 0)
            nums
        else
            simulateArray(update(nums), k-1)

    fun update(nums: IntArray): IntArray {
        val updated = nums.copyOf()
        for (i in nums.indices) {
            if ((i > 0) && (nums[i] > nums[i-1]))
                updated[i] += 1
            if ((i < nums.lastIndex) && (nums[i] <= nums[i+1]))
                updated[i] -= 1
        }
        return updated
    }
}
