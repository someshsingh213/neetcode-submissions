class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int []> res = new ArrayList<>();
        for(int i = 0; i<intervals.length-1; i++){
            int [] interval1 = intervals[i];
            int [] interval2 = intervals[i+1];

            int start1 = interval1[0];
            int end1 = interval1[1];

            int start2 = interval2[0];
            int end2 = interval2[1];

            if(end1<start2){
                res.add(interval1);
            } else {
                intervals[i+1][0] =  Math.min(start1, start2);
                intervals[i+1][1] = Math.max(end1, end2);
            }

        }

        res.add(intervals[intervals.length-1]);
        int [][] arr = new int[res.size()][2];
        for(int i = 0; i<arr.length; i++){
            arr[i] = res.get(i);
        }
        return arr;
    }
}
