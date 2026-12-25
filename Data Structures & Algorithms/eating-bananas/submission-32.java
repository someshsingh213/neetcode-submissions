class Solution {

    //n log m is the time complexity, whrere n is the number of items, and m is the max value of the n items in the array
    public int minEatingSpeed(int[] piles, int h) {
        int maxRate = 0;
        for(int i = 0; i<piles.length; i++){
            maxRate = Math.max(maxRate, piles[i]);
        }

        int l = 1;
        int r = maxRate;
        int m = l + (r-l)/2;
        int minTime = piles.length;
        int minRate = maxRate;
        
        while(r >= l){
            m = l + (r-l)/2;
            double time = 0;
            for(int i = 0; i<piles.length; i++){
                time = time + (double)Math.ceil((double) piles[i] / m);
            }
            if(time <= h){
                r = m - 1;
                minRate = Math.min(minRate, m);
            } else {
                l = m + 1;
            }
        }

        return minRate;
    }
}
