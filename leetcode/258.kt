class Solution {
    tailrec fun addDigits(num: Int): Int =
        if (num < 10) num else addDigits(sumDigits(num))

    tailrec fun sumDigits(num: Int, sum: Int = 0): Int =
        if (num == 0) sum else sumDigits(num / 10, sum + num % 10)
}
