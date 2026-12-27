class Solution {
    fun maxProductPair(nums: IntArray, target: Int): IntArray {
        var currentMax = Int.MIN_VALUE
        var maxProductPair = intArrayOf(-1, -1)

        for (i in 0..nums.lastIndex-1)
            for (j in i+1..nums.lastIndex)
                if (nums[i] + nums[j] == target && nums[i] != nums[j]) {
                    val product = nums[i] * nums[j]

                    if (product > currentMax) {
                        currentMax = product

                        if (nums[i] > nums[j])
                            maxProductPair = intArrayOf(i, j)
                        else
                            maxProductPair = intArrayOf(j, i)
                    }
                }

        return maxProductPair
    }
}
