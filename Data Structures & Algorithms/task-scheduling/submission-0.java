class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        Queue<int[]> queue = new LinkedList<>();

        int[] freq = new int[26];
        for(char task : tasks) {
            freq['Z' - task]++;
        }
        for(int f : freq){
            if(f > 0){
                maxHeap.offer(f);
            }
        }
        int time = 0;
        while (!maxHeap.isEmpty() || !queue.isEmpty()){
            if(!queue.isEmpty()){
                if(queue.peek()[1] <= time){
                    maxHeap.offer(queue.poll()[0]);
                }
            }
            if(!maxHeap.isEmpty()){
                int temp = maxHeap.poll();
                if(--temp != 0){
                    queue.add(new int[]{temp, time+n+1});
                }                
            }
            time++;
        }
        return time;
    }   
}
