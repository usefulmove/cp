class Solution {
    fun frequencySort(nums: IntArray): IntArray =
        nums
            .fold(mapOf<Int, Int>()) { acc, n ->
                if (n in acc)
                    acc + (n to acc[n]!!+1)
                else
                    acc + (n to 1)
            }.toList()
            .sortedWith(
                compareBy<Pair<Int, Int>> { (_, cnt) -> cnt }
                    .thenByDescending { (n, _) -> n }
            ).map { (n, cnt) -> List(cnt) {n} }
            .flatten()
            .toIntArray()
}
