object Solution {
    def findTheDifference(s: String, t: String): Char =
        (s + t).foldLeft(0)((acc, a) => acc ^ a.toInt).toChar
}
