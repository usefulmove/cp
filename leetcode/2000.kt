class Solution {
    fun reversePrefix(word: String, ch: Char): String {
        val i = word.indexOf(ch)
        val start = word.substring(0..i)
        val end = word.substring(i+1..word.lastIndex)
        return if (i < 0) word else start.reversed() + end
    }
}
