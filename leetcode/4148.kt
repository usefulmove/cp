class Solution {
    fun calculateScore(word: String, chars: String, limits: IntArray): Int {
        val counts = word.fold(mapOf<Char, Int>()) { acc, c -> when {
            !(c in chars) -> acc
            c in acc -> acc + (c to acc[c]!!+1)
            else -> acc + (c to 1)
        }}

        return counts.toList().sumOf { (c, count) ->
            min(count, limits[chars.indexOf(c)])
        }
    }
}

/*
class Solution {
    fun calculateScore(word: String, chars: String, limits: IntArray): Int {
        val charLimits: Map<Char, Int> =
            chars
                .toList()
                .zip(limits.toList())
                .map { (c, limit) ->  c to limit }
                .toMap()

        fun loop(cs: List<Char>, clims: Map<Char, Int>, score: Int = 0): Int {
            if (cs.isEmpty())
                return score

            val c: Char = cs.first()

            if (c in clims)
                return loop(
                    cs.drop(1),
                    if (clims[c] == 1) clims - c else clims + (c to clims[c]!!-1),
                    score + 1,
                )
            else
                return loop(cs.drop(1), clims, score)
        }

        return loop(word.toList(), charLimits)
    }
}
 */
