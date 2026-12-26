from typing import Callable, List

class Solution:
    def countConsistentStrings(self, allowed: str, words: List[str]) -> int:
        def isConsistentForAllowed(allowed_chars: str) -> Callable[[str], bool]:
            def f(word: str) -> bool:
                return all( c in allowed_chars for c in word )
            return f

        isConsistent = isConsistentForAllowed(allowed)

        return sum( isConsistent(word) for word in words )
