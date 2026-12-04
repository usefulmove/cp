class Solution {
    fun stableMountains(height: IntArray, threshold: Int): List<Int> {
        val stables = mutableListOf<Int>()

        for (i in 1..height.lastIndex)
            if (height[i-1] > threshold)
                stables.add(i)

        return stables
    }
}
