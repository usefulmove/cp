class Solution {
    fun internalAngles(sides: IntArray): DoubleArray {
        val sortedSides = sides.sorted()
        val a = sortedSides[0]
        val b = sortedSides[1]
        val c = sortedSides[2]

        if (c >= a + b)
            return doubleArrayOf()

        fun angle(x: Int, y: Int, z: Int): Double {
            val num = (y*y + z*z - x*x).toDouble()
            val den = (2 * y * z).toDouble()
            return kotlin.math.acos(num/den) * 180.0 / kotlin.math.PI
        }

        val out = mutableListOf<Double>()
        out.add(angle(a, b, c))
        out.add(angle(b, c, a))
        out.add(angle(c, a, b))

        return out.sorted().toDoubleArray()
    }
}

/*
class Solution:
    def internalAngles(self, sides: list[int]) -> list[float]:
        a, b, c = sorted(sides)

        if c >= a + b:
            return []

        def angle(x, y, z):
            num = y*y + z*z - x*x
            den = 2*y*z
            return math.acos(num / den) * 180 / math.pi

        out = []
        out.append(angle(a, b, c))
        out.append(angle(b, c, a))
        out.append(angle(c, a, b))

        return sorted(out)
 */
