object Solution {
    def halvesAreAlike(s: String): Boolean = {
        val eval = (s: String) => s count {"aeiouAEIOU" contains _}
        val (a, b) = s splitAt s.length/2
        
        eval(a) == eval(b)        
    }
}
