class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for(int num : nums){
            maxHeap.offer(num);
        }
        int result = 0;
        while(k > 0){
            result = maxHeap.poll();
            k--;
        }
        return result;
    }
}
