 class Solution {
    fun countDominantElements(nums: IntArray): Int {
        if (nums.size == 1)
            return 1

        var count = 0       

        for (i in nums.indices) {
            if (i == 0) {
                if (nums[i] >= nums[i+1])
                    count += 1
                continue
            }

            if (i == nums.lastIndex) {
                if (nums[i] >= nums[i-1])
                    count += 1
                continue
            }

            if (nums[i].toDouble() >= (nums[i-1].toDouble() + nums[i+1].toDouble()) / 2.0)
                count += 1
        }

        return count
    }
}
