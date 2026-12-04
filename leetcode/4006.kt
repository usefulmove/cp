class Solution {
    fun countValidPrefixes(s: String): Int {
        fun isValid(s: String): Boolean {
            val diff = s.sumOf {
                when (it) {
                    '0' -> -1
                    '1' -> 1
                    else -> 0
                }
            }
            return abs(diff) <= 1
        }

        var count = 0
        for (i in s.indices)
            if (isValid(s.slice(0..i)))
                count += 1
        return count
    }
}
