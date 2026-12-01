class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int res = nums[0];
        while( l <= r){
            if( nums[l] < nums[r] ){
                res = Math.min(res, nums[l]);
                break;
            }
            int m = l + (r - l) / 2;
            // Always check if the num is the least
            res = Math.min(res, nums[m]);
            if(nums[m] >= nums[l]){
                // Check the right side bc the left is in order from [l, mid]
                l = m + 1;
            }else{
                // Check the left side bc the right is in order from [mid, r]
                r = m - 1;
            }
        }
        return res;
    }
}
