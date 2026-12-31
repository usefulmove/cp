
from collections import Counter
class Solution:
    def countWords(self, words1: List[str], words2: List[str]) -> int:
        # determine set of one-count words in each list
        counts1 = Counter(words1)
        one_words1 = set( word for word, count in counts1.items() if count == 1 )

        counts2 = Counter(words2)
        one_words2 = set( word for word, count in counts2.items() if count == 1 )
        
        # return the number of words in the intersection of the sets
        return len(one_words1 & one_words2)
