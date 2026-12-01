class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] a = nums1;
        int[] b = nums2;

        int total = a.length + b.length;
        int half = Math.floorDiv(total, 2);

        // Ensure A < B 
        if(a.length > b.length){
            int[] temp = b;
            b = a;
            a = temp;
        }

        //Define the l and r pointers 
        int l = 0;
        int r = a.length - 1;
        
        //There is always a median 
        while(true){
            int i = Math.floorDiv(l+r, 2);
            int j = half - i - 2; // amount of length of b is needed to fulfil the parition
                                  // the minus 2 is for the mapping of total to index.

            // left is consider the end of left partition and right is the start of right partition
            int aLeft = (i >= 0) ? a[i] : Integer.MIN_VALUE;
            int aRight = (i + 1 < a.length) ? a[i + 1] : Integer.MAX_VALUE;
            int bLeft = (j >= 0) ? b[j] : Integer.MIN_VALUE;
            int bRight = (j + 1 < b.length) ? b[j + 1] : Integer.MAX_VALUE;

            //Check if its valid left parition
            if(aLeft <= bRight && bLeft <= aRight){
                // Odd Total
                if(total % 2 != 0){
                    return Math.min(aRight, bRight);
                }else{
                    return ( Math.max(aLeft, bLeft) + Math.min(aRight, bRight) ) / 2.0;  
                }
                
            }
            // A is too big so move l pointer left
            else if(aLeft > bRight ){
                r = i - 1;
            }else{
                l = i + 1;
            }
            
        }   


    }
}
