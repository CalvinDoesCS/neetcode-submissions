class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //Map from num to freq value 
        Map<Integer, Integer> count = new HashMap<>();

        List<Integer>[] freq = new List[nums.length + 1];
        for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }
        // Count each number
        for(int num : nums){
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        // Storing the frequency based on the index 
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            freq[entry.getValue()].add(entry.getKey());
        }
        int[] res = new int[k];
        int index = 0;
        //Go through each freq starting at the end for the highest
        for(int i = freq.length - 1; i > 0 && index < k; i--){
            //This inner loop checks for same freq
            for(int n : freq[i]){
                res[index++] = n;
                //Exit if the number of k is reached
                if(index == k){
                    return res;
                }
            }
        }
        return res;
    }
}
