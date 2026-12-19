class Solution {
    fun replaceDigits(s: String, i: Int = 0, acc: String = ""): String =
        when {
            i > s.lastIndex -> acc
            i % 2 == 0 -> replaceDigits(
                s,
                i + 1,
                acc + s[i],
            )
            else -> replaceDigits(
                s,
                i + 1,
                acc + (s[i-1].toInt() + s[i].toString().toInt()).toChar(),
            )
        }
}

/*
class Solution {
    fun replaceDigits(s: String): String {
        var out: String = ""

        for (i in s.indices)
            out +=
                if (i % 2 == 0)
                    s[i]
                else
                    (s[i-1].toInt() + s[i].toString().toInt()).toChar()

        return out
    }
}
 */
