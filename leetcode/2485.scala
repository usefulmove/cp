object Solution {
    def pivotInteger(n: Int): Int = {
        if (n <= 1) return n
        for (a <- 1 until n) {
            (1 to a).sum compare (a to n).sum match {
                case 0 => return a
                case 1 => return -1
                case _ => ()
            }
        }
        -1
    }
}
