class Solution {
    fun wordPattern(pattern: String, s: String): Boolean {
        val words = s.split(" ")

        if (pattern.length != words.size)
            return false

        val seen = mutableMapOf<String, String>()

        for ((elem, word) in pattern.toList().zip(words)) {
            val key = elem + "0"
            if (!(key in seen))
                seen[key] = word
            if (!(word in seen))
                seen[word] = key
            if (seen[key] != word || seen[word] != key)
                return false
        }

        return true
    }
}
