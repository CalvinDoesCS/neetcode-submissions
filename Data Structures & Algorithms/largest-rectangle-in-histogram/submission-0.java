class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> stack = new Stack<>(); // Holds a [indexStart, height]
        int maxArea = 0;

        for(int i = 0; i < heights.length; i++){
            int height = heights[i];
            int start = i;
            
            // If the curr height < stack top than it should be removed. 
            while(!stack.isEmpty() && stack.peek()[1] > height){

                // Pop the stack
                int[] pair = stack.pop();

                // Calculate the maxArea for that stack     
                maxArea = Math.max(maxArea, (i - pair[0]) * pair[1]);

                // Update the start for the curr height 
                start = pair[0];

            }   
            
            // Add the new curr height to the stack with the start 
            stack.push(new int[]{start, height});
        }

        // If the stack is not empty after looping then there are leftovers so calculate the rest
        for (int[] pair : stack) {
            int index = pair[0];
            int height = pair[1];
            maxArea = Math.max(maxArea, height * (heights.length - index));
        }
        return maxArea;
    }   
}
