class Solution {
    public int trap(int[] height) {
        int result = 0;
        int i = 0, j = height.length-1;
        int maxLeft = height[i];
        int maxRight = height[j];
        while(i < j){
            if(maxLeft < maxRight){
                i++;
                maxLeft = Math.max(maxLeft, height[i]);
                result += maxLeft - height[i];
            }
            else{
                j--;
                maxRight = Math.max(maxRight, height[j]);
                result += maxRight - height[j];
            }

        }

        return result;
    }
}
