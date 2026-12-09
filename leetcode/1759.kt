class Solution {
    fun countHomogenous(s: String): Int {
        val transitions = mutableListOf<Int>(0)

        for (i in 0..s.lastIndex-1)
            if (s[i] != s[i+1])
                transitions.add(i+1)
        transitions.add(s.length)

        val lengths =
            transitions
                .take(transitions.size-1)
                .zip(transitions.drop(1))
                .map { (a, b) -> b - a }

        val count: Long = lengths.sumOf { triangle(it) }

        return (count % 1_000_000_007).toInt()
    }

    fun triangle(n: Int): Long {
        val n = n.toLong()
        return n * (n + 1) / 2
    }
}

/*
class Solution {
    fun countHomogenous(s: String): Int {
        var i = 0
        var j = i
        var count = 0

        while (i < s.length) {
            if (s[i] == s[j]) {
                count += 1
                j += 1
                if (j > s.lastIndex) {
                    i += 1
                    j = i
                }
            } else {
                i += 1
                j = i
            }
        }

        return count % 1_000_000_007
    }
}
 */
