class Solution {
    fun validStrings(n: Int): List<String> =
        (0 until 2.0.pow(n.toDouble()).toInt())
            .map { it.toString(2).padStart(n, '0') }
            .filterNot { "00" in it }
}
