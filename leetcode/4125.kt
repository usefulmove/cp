class Solution {
    fun findMirrorException(nums: IntArray): Int {
        for (n in nums.toSet())
            if (!nums.contains(n.toString().reversed().toInt()))
                return n
        return -1
    }
}
