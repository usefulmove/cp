class Solution {
    fun halvesAreAlike(s: String): Boolean {
        val half = s.length / 2
        return vowels(s.slice(0..<half)) == vowels(s.slice(half..s.lastIndex))
    }

    fun vowels(s: String): Int =
        s.lowercase().count { it in "aeiou" }
}
