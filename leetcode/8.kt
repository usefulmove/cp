class Solution {
    fun myAtoi(
        s: String,
        state: Op = Op.TRIM,
        isPos: Boolean = true, // positive?
        base: Long = 0L,       // accumulator
    ): Int =
        if (s.isEmpty())
            myAtoi("ignore", Op.ROUND, isPos, base)
        else
            when (state) {
                Op.TRIM ->
                    myAtoi(s.trimStart(), Op.SIGN, isPos, base)
                Op.SIGN ->
                    if (s.first() == '+')
                        myAtoi(s.drop(1), Op.CONVERT, true, base)
                    else if (s.first() == '-')
                        myAtoi(s.drop(1), Op.CONVERT, false, base)
                    else
                        myAtoi(s, Op.CONVERT, isPos, base)
                Op.CONVERT -> {
                    val c = s.first()

                    if (c.isDigit())
                        myAtoi(
                            s.drop(1),
                            Op.CONVERT,
                            isPos,
                            min(
                                10 * base + c.digitToInt(),
                                Int.MAX_VALUE.toLong() shl 1,
                            ),
                        )
                    else
                        myAtoi("ignore", Op.ROUND, isPos, base)
                }
                Op.ROUND ->
                    (base * if (isPos) 1 else -1)
                        .coerceIn(
                            Int.MIN_VALUE.toLong(),
                            Int.MAX_VALUE.toLong(),
                        ).toInt()
            }

    enum class Op { TRIM, SIGN, CONVERT, ROUND }
}
