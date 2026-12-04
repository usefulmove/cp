class NumArray(val nums: IntArray) {
    fun sumRange(left: Int, right: Int): Int =
        nums.slice(left..right).sum()
}
