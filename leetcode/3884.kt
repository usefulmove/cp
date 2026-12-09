class Solution {
    fun firstMatchingIndex(s: String): Int {
        val n = s.length
        val mid = n / 2
        for (i in 0..mid)
            if (s[i] == s[n - i - 1])
                return i
        return -1
    }
}
