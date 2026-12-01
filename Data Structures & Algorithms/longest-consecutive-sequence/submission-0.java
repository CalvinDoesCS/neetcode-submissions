class Solution {
    public int longestConsecutive(int[] nums) {

        int result = 0;
        Set<Integer> set = new HashSet<>();
        
        for(int num : nums){
            set.add(num);
        }

        //Find the head of the sequence 
        for(int i = 0; i < nums.length; i++){
            //Check if the curr num has a prev num in set if not then its the head
            if(!set.contains(nums[i] - 1)){
                //If it is then we should loop + 1 and check the set if it exist
                int j = 1;
                while(set.contains(nums[i] + j)){ 
                    j++; 
                }
                result = Math.max(result, j);
            }
        }
        return result;
    }
}


