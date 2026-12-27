class Solution {
    fun minRotations(s: String): Int {
        val digits = listOf(0) + s.map { it.digitToInt() }

        return digits
            .take(digits.size - 1)
            .zip(digits.drop(1)) { a, b ->
                val n = abs(a - b)
                min(n, 10 - n)
            }.sum()
    }
}
