class Solution {
    fun triangularSum(nums: IntArray): Int =
        if (nums.size == 1)
            nums.first()
        else
            triangularSum(
                nums.take(nums.size - 1)
                    .zip(nums.drop(1)) {a, b -> (a + b) % 10}
                    .toIntArray()
            )
}
