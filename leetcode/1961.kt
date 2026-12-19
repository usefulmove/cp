class Solution {
    fun isPrefixString(s: String, words: Array<String>): Boolean =
        s == words.fold("") { acc, word ->
            acc + if (acc.length < s.length) word else ""
        }
}

/*
class Solution {
    fun isPrefixString(s: String, words: Array<String>): Boolean {
        var prefixString = ""
        for (word in words) {
            prefixString += word
            if (prefixString.length < s.length)
                continue
            break
        }
        return s == prefixString
    }
}
 */
