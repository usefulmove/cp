class Solution {
  public:
    int digitFrequencyScore(int n, int score = 0) {
        if (n == 0) {
            return score;
        } else {
            return digitFrequencyScore(n / 10, score + n % 10);
        }
    }
};


/*
class Solution {
    fun digitFrequencyScore(n: Int): Int = n.toString().fold(0) { acc, c -> acc + c.digitToInt() }
}

class Solution {
    fun digitFrequencyScore(n: Int): Int {
        val s = n.toString()
        var sum = 0
        for (c in s) sum += c.digitToInt()
        return sum
    }
}
 */
