class Solution {
    fun numSub(s: String): Int {
        val count: Long =
            s.split('0').sumOf {
                val n: Long = it.length.toLong()
                n * (n + 1) / 2
            }
        return (count % 1_000_000_007).toInt()
    }
}

/*
class Solution {
    fun numSub(s: String): Int {
        var count = 0

        outer@ for (i in s.indices) {
            if (s[i] == '0')
                continue
            for (j in i..s.lastIndex) {
                val sub = s.slice(i..j)
                if (!('0' in sub)) {
                    count += 1
                } else {
                    continue@outer
                }
            }
        }

        return count
    }
}
 */
