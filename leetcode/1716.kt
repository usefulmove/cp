class Solution {
    fun totalMoney(n: Int): Int {
        val b = 7      // base
        val q = n / b  // quotient
        val r = n % b  // remainder
        return ((2*q*r) + (r*r) + r + (q*b*b) + (q*q*b)) / 2
    }
}
