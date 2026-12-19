class Solution:
    def replaceDigits(self, s: str) -> str:
        def fn(i, c):
            if c in "0123456789":
                return chr(ord(s[i-1]) + int(c))
            else:
                return c

        out = [fn(i, c) for i, c in enumerate(s)]

        return "".join(out)
