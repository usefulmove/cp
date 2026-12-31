use std::collections::HashSet;

impl Solution {
    pub fn find_center(edges: Vec<Vec<i32>>) -> i32 {
        let mut aset: HashSet<i32> = HashSet::new();
        let mut bset: HashSet<i32> = HashSet::new();
        
        edges.iter()
            .for_each(|v| {aset.insert(v[0]); bset.insert(v[1]);});
        
        let sdiff = aset.intersection(&bset).collect::<HashSet<_>>();
        
        if sdiff.len() == 1 {return sdiff.into_iter().sum()}
        if aset.len() == 1 {return aset.into_iter().sum()}
        if bset.len() == 1 {return bset.into_iter().sum()}
        
        return -1 
    }
}
