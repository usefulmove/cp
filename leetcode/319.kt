class Solution {
    fun bulbSwitch(n: Int): Int = sqrt(n.toDouble()).toInt()
}

/*
class Solution {
    fun bulbSwitch(n: Int): Int =
        (1..n).count {
            (1..n).count { i -> it % i == 0 } % 2 == 1
        }
}

class Solution {
    fun bulbSwitch(n: Int): Int {
        val bulbs = MutableList(n) { false }

        for (round in 1..n)
            for (i in bulbs.indices)
                if ((i+1) % round == 0)
                    bulbs[i] = !bulbs[i]

        return bulbs.count { it }
    }
}

class Solution {
    fun bulbSwitch(n: Int): Int {
        fun loop(
            bulbs: MutableList<Boolean> = MutableList(n) { false },
            repeat: Int = n,
        ): Int { 
            if (repeat == 0)
                return bulbs.count { it }

            val round = n - repeat + 1

            for (i in bulbs.indices)
                if ((i+1) % round == 0)
                    bulbs[i] = !bulbs[i]

            return loop(bulbs, repeat-1)
        }

        return loop()
    }
}
 */
