object Solution {
    def countConsistentStrings(allowed: String, words: Array[String]): Int =
        words count {_ forall {allowed contains _}}
}
