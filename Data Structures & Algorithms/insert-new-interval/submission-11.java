class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int []> res = new ArrayList<>();
        for(int i= 0; i<intervals.length; i++){
            if(intervals[i][0] > newInterval[1]){
                res.add(newInterval);
                for(int j = i; j<intervals.length; j++){
                    res.add(intervals[j]);
                }

                int [][] resArr = new int [res.size()][2];
                for(int k = 0; k <res.size(); k++){
                    resArr[k] = res.get(k);
                }
                return resArr;
            } 

             else if(intervals[i][1] < newInterval[0]){
                res.add(intervals[i]);
            } else {
                newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
                newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            }


        }

        res.add(newInterval);
        int [][] resArr = new int [res.size()][2];
                for(int k = 0; k <res.size(); k++){
                    resArr[k] = res.get(k);
                }
                return resArr;
    }
}
