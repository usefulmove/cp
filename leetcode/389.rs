impl Solution {
    pub fn find_the_difference(s: String, t: String) -> char {
        s.bytes().chain(t.bytes())
            .fold(0, |acc, n| acc ^ n ) as char
    }
}
    
//impl Solution {
//    pub fn find_the_difference(s: String, t: String) -> char {
//        let mut vs = s.chars().collect::<Vec<char>>();
//        vs.sort();
//        
//        let mut vt = t.chars().collect::<Vec<char>>();
//        vt.sort();
//        
//        for (ct, cs) in vt.iter().zip(vs.iter()) {
//            if ct != cs { return *ct }
//        }
//        vt[s.len()]
//    }
//}
