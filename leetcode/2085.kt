class Solution {
    fun countWords(words1: Array<String>, words2: Array<String>): Int {
        val d1 = distincts(words1)
        val d2 = distincts(words2)
        return d1.count { it in d2 }
    }

    fun distincts(words: Array<String>): List<String> =
        words
            .fold(mapOf<String, Int>()) { cnts, s ->
                if (s in cnts)
                    cnts + (s to cnts[s]!!+1)
                else
                    cnts + (s to 1)
            }.filter { (s, cnt) -> cnt == 1 }
            .map { (s, cnt) -> s }
}
