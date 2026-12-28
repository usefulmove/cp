class Solution {
    fun isRectangleOverlap(rec1: IntArray, rec2: IntArray): Boolean {
        val (ax1, ay1, ax2, ay2) = rec1
        val (bx1, by1, bx2, by2) = rec2
        return !(ax2 <= bx1 || ay2 <= by1 || bx2 <= ax1 || by2 <= ay1)
    }
}
