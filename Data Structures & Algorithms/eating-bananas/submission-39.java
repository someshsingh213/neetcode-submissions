class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxRate = piles[0];
        for(int i = 0; i<piles.length; i++){
            maxRate = Math.max(maxRate, piles[i]);
        }

        double time = piles.length;

        int l = 1;
        int r = maxRate;
        int m = l + (r-l)/2;

        
        while(l<=r){
            time = 0;
            m = l + (r-l)/2;
            for(int i = 0; i<piles.length; i++){
                time = time + Math.ceil(((double)piles[i])/m);
            }

            if(time<=h){
                r = m - 1;
                maxRate = Math.min(maxRate, m);
            } else {
                l = m+1;
            }
        }

        return maxRate;
    }
}
