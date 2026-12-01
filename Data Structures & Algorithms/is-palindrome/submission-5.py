class Solution:
    def isPalindrome(self, s: str) -> bool:
        # 2 Pointer
        i, j = 0, len(s) - 1

        while j > i:
            # Consider only alpha numerical
            # Could use .isalpha and .isDigit
            if not s[i].isalnum():
                i += 1
            elif not s[j].isalnum():
                j -= 1
            # Ensure both are lower case when comparing
            elif s[i].lower() != s[j].lower():
                return False
            else:
                i += 1
                j -= 1
        return True
            