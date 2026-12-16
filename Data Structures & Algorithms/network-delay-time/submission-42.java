class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int minTime = 0;
        //build adjacency list
        Map<Integer, List<int[]>> adjacencyList = new HashMap<>();
        for(int i = 0; i<times.length; i++){
            if(adjacencyList.containsKey(times[i][0])){
                
            } else {
                adjacencyList.put(times[i][0], new ArrayList<>());
            }
            adjacencyList.get(times[i][0]).add(new int[] {times[i][1], times[i][2]});
        }

        //create minHeap
        Queue<int []> minHeap = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        minHeap.offer(new int[] {k, 0});
        Set<Integer> visited = new HashSet<>();
        //loop over heap until its empty
        while(!minHeap.isEmpty()){
            int[] pair1 = minHeap.poll();
            
            int n1 = pair1[0];
            int w1 = pair1[1];
            if(visited.contains(n1)){
                continue;
            }
            minTime = w1;
            visited.add(n1);
            if(adjacencyList.containsKey(n1)){
                List<int[]> neighbors = adjacencyList.get(n1);
                for(int[] neighbor: neighbors){
                    int n2 = neighbor[0];
                    int w2 = neighbor[1];
                    if(!visited.contains(n2)){
                        minHeap.offer(new int [] {n2, minTime+w2});
                    }
                }
            }

        }

        if(visited.size() == n){
            return minTime;
        } else {
            return -1;
        }

    }
}
