class Solution {
    fun similarPairs(words: Array<String>): Int {
        val keys = words.map { key(it) }

        var count = 0

        for (i in 0..words.lastIndex-1) {
            for (j in i+1..words.lastIndex) {
                if (keys[i] == keys[j])
                    count += 1
            }
        }
                
        return count
    }

    fun key(word: String): String =
        word.toSet().sorted().joinToString("")
}
