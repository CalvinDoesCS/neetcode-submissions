class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        
        # Map the count to string
        # default dict will give a list for every key when first accessed
        result_dict = defaultdict(list)

        for word in strs:
            
            # Map the letter to letter count
            # Hash Map will work here as well
            count = [0] * 26
            for letter in word:
                count[ord(letter) - ord('a')] += 1
            # add the word in the dictonary 
            result_dict[tuple(count)].append(word)
        return result_dict.values()
