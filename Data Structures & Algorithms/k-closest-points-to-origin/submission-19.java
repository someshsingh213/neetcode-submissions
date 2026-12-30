class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Queue<double[]> maxHeap = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));
        for(int i = 0; i<points.length; i++){
            double x = points[i][0] * 1.0;
            double y = points[i][1] * 1.0;
            double d =  (Math.sqrt(x*x + y*y));
            double [] item = new double []{d, x, y};
            maxHeap.offer(item);
            if(maxHeap.size() > k ){
                maxHeap.poll();
            }
        }

        List<int []> res = new ArrayList<>();
        while(maxHeap.size()!=0){
           double [] item =  maxHeap.poll();
           res.add(new int [] {(int)item[1], (int)item[2]});
        }

        int [][] arr  = new int [res.size()][2];
        for(int i = 0; i<res.size(); i++){
            arr[i] = res.get(i);
        }
        return arr;
    }
}
