import collection.mutable.Map

object Solution {
    def kthDistinct(arr: Array[String], k: Int): String = {
        /* calculate string counts */
        var counts = Map[String, Int]()
        
        arr foreach {s =>
            counts contains s match {
                case true => counts(s) += 1
                case _ => counts += (s -> 1)
            }
        }
        
        /* select kth distinct string */
        val distincts = arr filter {(counts filter {_._2 == 1}) contains _}
        
        if (distincts.length < k) return ""
        
        distincts(k - 1)
    }
}
