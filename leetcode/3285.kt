class Solution {
    fun stableMountains(height: IntArray, threshold: Int): List<Int> {
        val stables = mutableListOf<Int>()

        for (i in 1..height.lastIndex)
            if (height[i-1] > threshold)
                stables.add(i)

        return stables
    }
}

/*
class Solution {
    fun stableMountains(height: IntArray, threshold: Int): List<Int> {
        fun loop(
            mountains: List<List<Int>>,
            previous: Int,
            stables: List<Int> = listOf(),
        ): List<Int> =
            if (mountains.isEmpty())
                stables
            else
                loop(
                    mountains.drop(1),
                    mountains.first().last(),
                    if (previous > threshold)
                        stables + mountains.first().first()
                    else
                        stables,
                )

        return loop(
            height.toList().withIndex().map { (i, h) -> listOf(i, h) }.drop(1),
            height.first()
        )
    }
}
 */
