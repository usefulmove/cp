class Solution {
    fun canAliceWin(n: Int): Boolean {
        fun simulate(
            stones: Int = n,
            isAlicesTurn: Boolean = true,
            stonesOnTurn: Int = 10,
        ): Boolean =
            if (stones < 0)
                isAlicesTurn
            else
                simulate(
                    stones - stonesOnTurn,
                    !isAlicesTurn,
                    stonesOnTurn - 1,
                )
        return simulate()
    }
}
