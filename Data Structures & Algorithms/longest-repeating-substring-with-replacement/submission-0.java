class Solution {
    public int characterReplacement(String s, int k) {

        int i = 0, j = 0;
        int[] arr = new int[26];
        int ans = 0;
        int max = 0;
        while(j < s.length()){

            // Increment the char to number 
            arr[s.charAt(j) - 'A']++; 

            //Keep Track of the most frequent. 
            max = Math.max(max, arr[s.charAt(j) - 'A']);

            //if above k, shorten the window at i  
            if(j - i + 1 - max > k){
                arr[s.charAt(i) - 'A']--; 
                i++;
            }
            //keep track of the longest sub
            ans = Math.max(ans,j - i + 1);
            j++;
        }

        return ans;
    }
}
