class Solution:
    def generateParenthesis(self, n: int) -> List[str]:
        res = []

        def backtrack(curr, openP, closeP):
            if openP == 0 and closeP == 0:
                res.append(curr)
                return
            
            if openP > 0:
                backtrack(curr + "(", openP - 1, closeP)
            
            if closeP > openP:
                backtrack(curr + ")", openP, closeP - 1)

        backtrack("", n, n)
        return res