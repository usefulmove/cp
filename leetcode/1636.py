from collections import Counter
class Solution:
    def frequencySort(self, nums: List[int]) -> List[int]:
        counts = Counter(nums)
        counts = [ [count, n] for n, count in counts.items() ]
        counts = list(sorted(counts, key=lambda tup: (tup[0], -tup[1])))

        nested = [ [n] * count for count, n in counts ]
        return [ a for subseq in nested for a in subseq ]
