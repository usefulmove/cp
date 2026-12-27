class Solution {
    fun maxLevel(x: Int, fastRate: Int, slowRate: Int, t: Int): Int =
        if (x < 70) {
            val marginCost = fastRate * (70 - x)
            if (t > marginCost)
                return maxLevel(70, fastRate, slowRate, t - marginCost)
            x + t / fastRate
        } else {
            min(100, x + t / slowRate)
        }
}
