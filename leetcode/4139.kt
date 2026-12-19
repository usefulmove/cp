class Solution {
    fun longestGoodSubsequence(nums: IntArray): Int =
        nums.size / 2 + (nums.size and 1)
}

/*
class Solution {
    fun longestGoodSubsequence(nums: IntArray): Int {
        var count = 1
        var i = 0
        var iOld = i

        for (i in nums.indices) {
            if ((i - iOld) in primes) {
                count += 1
                iOld = i
            }
        }        

        return count
    }

    val primes: IntArray =
        intArrayOf(
            2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41,
            43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97,
        )
}
 */
