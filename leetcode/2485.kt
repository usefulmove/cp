class Solution {
    fun pivotInteger(n: Int): Int {
        for (p in 0..n) {
            val suma = (0..p).sum()
            val sumb = (p..n).sum()
            if (suma == sumb)
                return p
            if (suma > sumb)
                return -1
        }
        return -1
    }
}
