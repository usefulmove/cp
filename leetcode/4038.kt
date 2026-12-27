class Solution {
    fun countSpecialIntegers(nums: IntArray): Int {
        fun isSpecial(n: Int): Boolean {
            val indices =
                nums
                    .withIndex()
                    .filter { (i, a) -> n == a }
                    .map { (i, a) -> i }
    
            return indices
                .take(indices.size - 1)
                .zip(indices.drop(1)) { a, b -> b - a }
                .all { 1 == it }
        }

        return nums.distinct().count { isSpecial(it) }
    }
}
