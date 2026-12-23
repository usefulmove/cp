class Solution {
    fun minDeletion(s: String, k: Int): Int {
        val counts =
            s
                .fold(mapOf<Char, Int>()) { acc, c -> 
                    if (c in acc)
                        acc + (c to acc[c]!!+1)
                    else
                        acc + (c to 1)
                }
                .toList()
                .sortedBy { (c, count) -> count }

        val deletions =
            if (counts.size < k)
                0
            else
                counts
                    .take(counts.size - k)
                    .sumOf { (c, count) -> count }

        return deletions
    }
}
