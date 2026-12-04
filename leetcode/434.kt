class Solution {
    fun countSegments(s: String): Int =
        s.split(" ").filter { it.length > 0 }.size
}
