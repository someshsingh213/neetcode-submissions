class Solution {
    public int[][] kClosest(int[][] points, int k) {
Queue<int[]> maxHeap = new PriorityQueue<>((a, b) -> (b[0]*b[0] + b[1]*b[1]) - (a[0]*a[0] + a[1]*a[1]));

        for(int i = 0; i<points.length; i++){
            maxHeap.offer(points[i]);
            if(maxHeap.size() > k ){
                maxHeap.poll();
            }
        }

        List<int []> res = new ArrayList<>();
        while(maxHeap.size()!=0){
           int [] item =  maxHeap.poll();
           res.add(item);
        }

        int [][] arr  = new int [res.size()][2];
        for(int i = 0; i<res.size(); i++){
            arr[i] = res.get(i);
        }
        return arr;
    }
}
