class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int i = 0;
        int j = matrix.length - 1;
        int row = 0;
        while(i <= j){
            int mid = i + (j - i) / 2;
            // Target is > Upper bound 
            if(matrix[mid][matrix[0].length - 1] < target){
                i = mid + 1;
            }else if(matrix[mid][0] > target){
                j = mid - 1;
            }else{
                row = mid;
                break;
            }
        }
        // Now Search thru the row found
        i = 0;
        j = matrix[0].length - 1;
        while(i <= j){
            int mid = i + (j - i) / 2;
            // Target is > Upper bound 
            if(matrix[row][mid] < target){
                i = mid + 1;
            }else if(matrix[row][mid] > target){
                j = mid - 1;
            }else{
                row = mid;
                return true;
            }
        }
        return false;
    }
}
