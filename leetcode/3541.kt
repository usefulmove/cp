class Solution {
    fun maxFreqSum(s: String): Int {
        val counts =
            s.fold(mapOf<Char, Int>()) { acc, c ->
                if (c in acc)
                    acc + (c to acc[c]!!+1)
                else
                    acc + (c to 1)
            }

        val consCounts =
            counts
                .filter { (c, _) -> !(c in vowels) }
                .map { (_, count) -> count }
                .sortedDescending()
            
        val vowelCounts =
            counts
                .filter { (c, _) -> c in vowels }
                .map { (_, count) -> count }
                .sortedDescending()
            
        val mostFreqCons =
            if (consCounts.isEmpty()) 0 else consCounts.first()

        val mostFreqVowel =
            if (vowelCounts.isEmpty()) 0 else vowelCounts.first()

        return mostFreqCons + mostFreqVowel
    }

    val vowels: String = "aeiou"
}
