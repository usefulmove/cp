class Solution {
    fun toggleLightBulbs(bulbs: List<Int>): List<Int> =
        bulbs
            .fold(listOf<Int>())
                { acc, b ->  if (b in acc) acc - b else acc + b }
            .sorted()
}

/*
class Solution {
    fun toggleLightBulbs(bulbs: List<Int>, state: List<Int> = listOf()): List<Int> {
    val counts = mutableMapOf<Int, Int>()
        for (b in bulbs)
            if (b in counts)
                counts[b] = counts[b]!! + 1
            else
                counts[b] = 1
        val remaining =
            counts
                .filter { (_, count) -> count % 2 == 1 }
                .map { (key, _) -> key }
                .sorted()
        return remaining
    }
}

class Solution {
    fun toggleLightBulbs(bulbs: List<Int>, state: List<Int> = listOf()): List<Int> {
        if (bulbs.isEmpty())
            return state.sorted()
        val current = bulbs.first()
        return toggleLightBulbs(
            bulbs.drop(1),
            if (state.contains(current))
                state - current
            else
                state + current,
        )
    }
}
 */
