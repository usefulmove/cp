impl Solution {
    pub fn longest_good_subsequence(nums: Vec<i32>) -> i32 {
        (nums.len() / 2 + (nums.len() & 1)) as i32
    }
}
