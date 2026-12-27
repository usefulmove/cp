use std::collections::HashMap;

impl Solution {
    pub fn most_frequent_even(nums: Vec<i32>) -> i32 {
        let mut cnts: HashMap<i32, i32> = HashMap::new();
        
        /* calculate counts */
        nums.iter()
            .filter(|&n| n % 2 == 0)
            .for_each(|n| {
                match cnts.contains_key(n) {
                    true => cnts.insert(*n, cnts.get(n).unwrap() + 1),
                    false => cnts.insert(*n, 1),
                };
             });
        
        /* find most frequent */
        cnts.iter()
            .fold((-1, 0), |(mut mval, mcnt), (&val, &cnt)| {
                if (cnt > mcnt) || (cnt == mcnt && mval > val) {
                    mval = val 
                }
                (mval, mcnt.max(cnt))
             }).0
    }
}
