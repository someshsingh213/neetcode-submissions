class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        //sort them by their starting intervals
        //if (i+1)th start >= ith end, we good, continue
        // else remove(i+1th) i.e. rem++;
        //set i+1th = ith element and keep going
        Arrays.sort(intervals, (a,b) -> a[0]!= b[0]?a[0]-b[0]:a[1]-b[1]);
        int rem = 0;
        for(int i = 0; i<intervals.length-1; i++){
            int [] interval1 = intervals[i];
            int [] interval2 = intervals[i+1];

            if(interval2[0] >= interval1[1]){
                continue;
            } else {
                rem++;
                if(interval1[1]>interval2[1]){
                    intervals[i+1] = intervals[i+1];
                } else {
                    intervals[i+1] = intervals[i];
                }
                
            }
        }
        return rem;
    }

    
}
