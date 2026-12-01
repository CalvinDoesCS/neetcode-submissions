class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:

        # Mapping num to count
        num_map = {}
        for num in nums:
            num_map[num] = num_map.get(num,0) + 1
        
        # change the mapping to freq to num list
        freq_to_num = defaultdict(list)

        for num, freq in num_map.items():
            freq_to_num[freq].append(num)

        res = []
        for freq in sorted(freq_to_num.keys(),reverse=True):

            if k == 0:
                break

            for num in freq_to_num[freq]:
                res.append(num)
                k -= 1
    
        return res