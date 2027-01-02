class Solution {
    fun solveQueries(nums: IntArray, queries: IntArray): List<Int> {
        fun closestEqual(i: Int): Int {
            val distances =
                nums
                    .withIndex()
                    .filter { (j, n) -> n == nums[i] && j != i }
                    .map { (j, _) ->
                        val o = abs(j - i)
                        min(o, nums.size - o)
                    }

            if (distances.isEmpty())
                return -1

            return distances.min()
        }

        return queries.map { closestEqual(it) }
    }
}
