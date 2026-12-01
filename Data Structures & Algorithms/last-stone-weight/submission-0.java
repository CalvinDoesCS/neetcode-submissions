class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i = 0; i < stones.length; i++){
            maxHeap.offer(stones[i]);
        }
        while(maxHeap.size() > 1){
            int largest = maxHeap.poll();
            int largest2 = maxHeap.poll();

            if(largest > largest2){
                maxHeap.offer(largest - largest2);
            }else if(largest < largest2){
                 maxHeap.offer(largest2 - largest);
            }
        }
        if(maxHeap.size() == 1){
            return maxHeap.peek();
        }
        return 0;
    }
}
