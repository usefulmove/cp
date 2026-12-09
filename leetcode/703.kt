class KthLargest(val k: Int, nums: IntArray) {
    var stream: List<Int>

    init {
        stream = nums.toList().sortedDescending()
    }

    fun add(n: Int): Int {
        stream = (stream + n).sortedDescending()
        return stream[k-1]   
    }
}
