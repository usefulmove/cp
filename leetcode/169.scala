object Solution {
    def majorityElement(nums: Array[Int]): Int = {
        val mid: Int = nums.length / 2
        val sorted = nums.sorted
        sorted(mid)
    }
}
