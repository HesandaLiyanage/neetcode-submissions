class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        hashMapA, hashMapB = {} , {}

        if len(s) != len(t):
            return False
        for i in range(len(s)):
            hashMapA[s[i]] = 1 + hashMapA.get(s[i] , 0)
            hashMapB[t[i]] = 1 + hashMapB.get(t[i] , 0)
        for c in hashMapA:
            if hashMapA[c] != hashMapB.get(c, 0):
                return False

        return True
