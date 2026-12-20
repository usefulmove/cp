class Solution {
    fun extremumRatioSum(nums: IntArray): Double {
        var mn: Double
        var mx: Double
        var sum: Double = 0.0
        for (i in nums.indices) {
            mn = nums[i].toDouble()
            mx = nums[i].toDouble()
            for (j in i..nums.lastIndex) {
                val n = nums[j].toDouble()
                if (mn > n) mn = n
                if (mx < n) mx = n
                sum += mx / mn
            }
        }
        return sum
    }
}
