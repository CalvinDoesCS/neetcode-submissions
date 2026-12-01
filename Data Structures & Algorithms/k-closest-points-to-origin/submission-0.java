class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((i,j) -> Double.compare(Math.sqrt(i[0]*i[0] + i[1]*i[1]),Math.sqrt(j[0]*j[0] + j[1]*j[1])));

        for(int[] point : points){
            pq.offer(point);
        }
        int[][] res = new int[k][2];
        for(int i = 0; i < k; i++){
            int[] point = pq.poll();
            res[i][0] = point[0];
            res[i][1] = point[1];
        }
        return res;
    }   
}
