class Solution:

    def isPerm(self, s1: str, s2: str):
        map_1 = {}
        map_2 = {}

        for c in s1:
            map_1[c] = map_1.get(c,0) + 1
        for c in s2:
            map_2[c] =  map_2.get(c,0) + 1
        return map_1 == map_2
    def checkInclusion(self, s1: str, s2: str) -> bool:
        
        i = 0
        j = len(s1)

        while j <= len(s2):
            sub = s2[i:j]

            if self.isPerm(s1, sub):
                return True
            i+=1
            j+=1
        return False