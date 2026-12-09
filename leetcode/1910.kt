class Solution {
    fun removeOccurrences(s: String, part: String): String {
        var last = s
        var wip = s.replaceFirst(part, "")
        while (wip != last) {
            last = wip
            wip = wip.replaceFirst(part, "")
        }
        return wip
    }
}
