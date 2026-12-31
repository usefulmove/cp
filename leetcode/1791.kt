class Solution {
    fun findCenter(edges: Array<IntArray>): Int {
        var seen = setOf<Int>()
        for (edge in edges)
            for (node in edge)
                if (node in seen) return node else seen += node
        return -1
    }
}

/*
class Solution {
    fun findCenter(edges: Array<IntArray>): Int =
        edges
            .fold(mapOf<Int, Int>()) { cnts, edge ->
                edge
                    .fold(cnts) { cs, node ->
                        if (node in cs)
                            cs + (node to cs[node]!!+1)
                        else
                            cs + (node to 1)
                    }
            }.filter { (node, cnt) -> cnt == edges.size }
            .keys
            .first()
}
 */
