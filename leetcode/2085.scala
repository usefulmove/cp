object Solution {
    def countWords(words1: Array[String], words2: Array[String]): Int = {
        def uniqSet(words: Array[String]): Set[String] = {
            var counts = scala.collection.mutable.HashMap[String, Int]()
            
            words foreach {word => counts contains word match {
                case true => counts(word) += 1
                case _ => counts(word) = 1
            }} // determine word counts
            
            (counts flatMap {p => if (p._2 == 1) Some(p._1) else None})
            .toSet // set of unique words
        }
        
        (uniqSet(words1) intersect uniqSet(words2))
        .size // size of set intersection
    }
}
