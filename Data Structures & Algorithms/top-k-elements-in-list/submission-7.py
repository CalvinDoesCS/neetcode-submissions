class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        kMap = defaultdict(list)

        for num in nums:


            if not kMap.get(num):
                kMap[num] = 0

            kMap[num] += 1

        freq = [[] for i in range(len(nums) + 1)]

        for num, kFreq in kMap.items():
            freq[kFreq].append(num)
        
        res = []
        for i in range(len(freq)-1, 0, -1):
            if k == 0:
                break
            for num in freq[i]:
                res.append(num)
                k-=1
        return res
            
        

        