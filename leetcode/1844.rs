impl Solution {
    pub fn replace_digits(s: String) -> String {
        let res = s.chars()
            .collect::<Vec<char>>();
        let abet = String::from("abcdefghijklmnopqrstuvwxyz").chars()
            .collect::<Vec<char>>();
        
        s.chars()
            .enumerate()
            .map(|(i, c)| {
                match c.to_digit(10) {
                    Some(n) => {
                        let ind =  abet
                            .binary_search(&res[i - 1])
                            .unwrap();
                        
                        abet[ind + n as usize]
                    }
                    None => c,
                }
             })
            .collect::<String>()
    }
}
