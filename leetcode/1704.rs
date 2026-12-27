impl Solution {
    pub fn halves_are_alike(s: String) -> bool {
        let eval = |s: &str| s.chars()
            .filter(|&c| "aeiouAEIOU".contains(c))
            .count();
        let (a, b) = s.split_at(s.len()/2);
        
        eval(a) == eval(b)
    }
}
