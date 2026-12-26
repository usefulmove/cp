class Solution {
    fun countConsistentStrings(
        allowed: String,
        words: Array<String>,
    ): Int {
        fun isConsistent(s: String): Boolean {
            for (c in s.toSet())
                if (!(c in allowed))
                    return false
            return true
        }

        return words.count { isConsistent(it) }
    }
}

/*
class Solution {
    fun countConsistentStrings(
        allowed: String,
        words: Array<String>,
    ): Int {
        fun isConsistent(s: String): Boolean {
            for (c in s.toSet())
                if (!(c in allowed))
                    return false
            return true
        }

        var count = 0
        
        for (word in words)
            if (isConsistent(word))
                count += 1

        return count
    }
}
 */
