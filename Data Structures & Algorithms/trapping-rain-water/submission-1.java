class Solution {
    public int trap(int[] height) {

        int i = 0;
        int j = height.length - 1;

        int leftMax = height[i];
        int rightMax = height[j];

        int result = 0;
        while(i <= j){
            if(leftMax < rightMax){
                int water = leftMax - height[i];
                leftMax = Math.max(leftMax, height[i] );
                System.out.println(water);
                if (water > 0) result += water;
                i++;
            }else{
                int water = rightMax - height[j];
                rightMax = Math.max(rightMax,height[j]);
                System.out.println("2:" + water);
                if (water > 0) result += water;
                j--;
            }
        }
        return result;
    }
}
