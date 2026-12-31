class Solution {
    fun kthDistinct(arr: Array<String>, k: Int): String =
        arr
            .fold(mapOf<String, Int>()) { cnts, s ->
                if (s in cnts)
                    cnts + (s to cnts[s]!!+1)
                else
                    cnts + (s to 1)
            }.filter { (s, cnt) -> cnt == 1 }
            .map { (s, cnt) -> s } 
            .getOrElse(k - 1) { "" }
}
