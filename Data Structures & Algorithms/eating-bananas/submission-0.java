class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int i = 1;
        int j = Arrays.stream(piles).max().getAsInt();
        int k = j;     
        while( i <= j){
            int mid = i + (j - i) / 2;

            int time = 0;
            for(int pile = 0; pile < piles.length; pile++){
                // See how much time for each pile
                time += Math.ceil((double)piles[pile] / mid);
            }
            // If greater monkey should have higher k
            if(time > h) {
                i = mid + 1;
            // if Less monkey should try to eat more less
            }else if(time <= h){
                k = mid;
                j = mid - 1;
            }
        }
        return k;
    }
}

