class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:

        # Mapping num to count
        num_map = {}
        for num in nums:
            num_map[num] = num_map.get(num,0) + 1
        
        # Uses the index as freq and have a list of nums
        freq_to_num = [[] for i in range(len(nums) + 1)]

        for num, freq in num_map.items():
            freq_to_num[freq].append(num)

        res = []
        for i in range(len(freq_to_num) - 1, 0, -1):

            if k == 0:
                break

            for num in freq_to_num[i]:
                res.append(num)
                k -= 1
    
        return res