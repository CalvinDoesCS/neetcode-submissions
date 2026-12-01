class Solution {

    public int maxArea(int[] heights) {
        int maxWater = 0;
        int i = 0, j = heights.length-1;

        while(j > i){
            int water = (j - i) * Math.min(heights[i],heights[j]);

            maxWater = Math.max(maxWater, water);

            if(heights[i] < heights[j]){
                i++;
            }else{
                j--;
            }
        }

        return maxWater;
    }
}
