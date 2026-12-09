class Solution {
    fun consecutiveSetBits(n: Int): Boolean {
        val bits = n.toString(2)
        var numSetBitPairs = 0
        for (idx in bits.indices) {
            if (idx == bits.lastIndex)
                continue
            val pair = bits.substring(idx..idx+1)
            if (pair == "11")
                numSetBitPairs += 1
        }
        return numSetBitPairs == 1
    }
}

/*
class Solution {
    fun consecutiveSetBits(n: Int): Boolean {
        val bits: List<String> =
            n
                .toString(2)
                .toList()
                .map { it.toString() }
        val consecutiveSetPairs =
            bits.take(bits.size-1)
                .zip(bits.drop(1))
                .filter { (a, b) -> a + b == "11" }
        return consecutiveSetPairs.size == 1
    }
}
 */
