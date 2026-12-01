class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        
        # 2 Pointer
        i, j = 0, len(numbers) - 1

        while j > i:
            
            sumNum = numbers[i] + numbers[j]

            # Sum is too large move j
            if sumNum > target:
                j -= 1
            elif sumNum < target:
                i += 1
            else:
                return [i+1, j+1]
        return []

