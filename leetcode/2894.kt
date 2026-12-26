class Solution {
    fun differenceOfSums(n: Int, m: Int): Int =
        (0..n).sumOf { if (it % m == 0) -it else it }
}

/*
class Solution {
    fun differenceOfSums(n: Int, m: Int): Int {
        val num1 = (0..n).filter { it % m != 0 }.sum()
        val num2 = (0..n).filter { it % m == 0 }.sum()       
        return num1 - num2
    }
}
 */
