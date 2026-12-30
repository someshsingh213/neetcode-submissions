class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for(int i = 0; i<points.length; i++){
            int x = points[i][0];
            int y = points[i][1];
            int d =  x*x + y*y;
            int [] item = new int []{d, x, y};
            maxHeap.offer(item);
            if(maxHeap.size() > k ){
                maxHeap.poll();
            }
        }

        List<int []> res = new ArrayList<>();
        while(maxHeap.size()!=0){
           int [] item =  maxHeap.poll();
           res.add(new int [] {(int)item[1], (int)item[2]});
        }

        int [][] arr  = new int [res.size()][2];
        for(int i = 0; i<res.size(); i++){
            arr[i] = res.get(i);
        }
        return arr;
    }
}
