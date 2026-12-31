object Solution {
    def findCenter(edges: Array[Array[Int]]): Int = {
        var aset: Set[Int] = Set()
        var bset: Set[Int] = Set()
        
        edges
            .foreach(vec => {
                aset = aset + vec(0)
                bset = bset + vec(1)
            })
        
        val sdiff: Set[Int] = aset.intersect(bset)
        
        if (sdiff.size == 1) {return sdiff.sum}
        if (aset.size == 1) {return aset.sum}
        if (bset.size == 1) {return bset.sum}
        
        -1
    }
}
