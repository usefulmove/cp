class Solution:
    def kthDistinct(self, arr: List[str], k: int) -> str:
        counts = {}
        for s in arr:
            if s in counts:
                counts[s] += 1
            else:
                counts[s] = 1

        distincts = list( s for s in counts if counts[s] == 1 )

        return distincts[k-1] if len(distincts) >= k else ''
