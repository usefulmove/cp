class Solution {
    fun mostFrequentEven(nums: IntArray): Int {
        val evenCounts =
            nums
                .filter { it and 1 == 0 }
                .fold(mapOf<Int, Int>()) { acc, n -> 
                    if (n in acc)
                        acc + (n to acc[n]!!+1)
                    else
                        acc + (n to 1)
                }

        if (evenCounts.isEmpty())
            return -1

        return evenCounts
            .toList()
            .sortedWith(
                compareByDescending<Pair<Int, Int>> { it.second }
                    .thenBy { it.first }
            )
            .first()
            .first
    }
}
