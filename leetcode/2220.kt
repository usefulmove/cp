class Solution {
    fun minBitFlips(start: Int, goal: Int): Int {
        val n =
            max(start, goal)
                .toString(2)
                .length

        val bitStrings =
            listOf(start, goal)
                .map { it.toString(2).padStart(n, '0') }

        return bitStrings[0]
            .zip(bitStrings[1])
            .sumOf { (a, b) -> abs(a - b) }
    }
}
