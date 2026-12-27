impl Solution {
    pub fn majority_element(nums: Vec<i32>) -> i32 {
        let mut o = nums.clone();
        o.sort();
        o[nums.len()/2]
    }
}
