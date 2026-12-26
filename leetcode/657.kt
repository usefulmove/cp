class Solution {
    tailrec fun judgeCircle(
        moves: String,
        pos: Pair<Int, Int> = Pair(0, 0),
    ): Boolean =
        if (moves.isEmpty())
            pos == Pair(0, 0)
        else
            judgeCircle(
                moves.drop(1),
                when (moves.first()) {
                    'R' -> Pair(pos.first + 1, pos.second)
                    'L' -> Pair(pos.first - 1, pos.second)
                    'U' -> Pair(pos.first, pos.second + 1)
                    'D' -> Pair(pos.first, pos.second - 1)
                    else -> pos
                },
            )
}
