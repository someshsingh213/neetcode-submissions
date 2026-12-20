class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        //adjacency list
        Map<Integer, List<int []>> adjacencyList = new HashMap<>();
        for(int i = 0; i<times.length; i++){
            int startNode = times[i][0];
            int endNode = times[i][1];
            int time = times[i][2];

            if(adjacencyList.containsKey(startNode)){
                
            } else {
                adjacencyList.put(startNode, new ArrayList<>());
            }
            adjacencyList.get(startNode).add(new int [] {endNode, time});
        }
        //minHeap with node and time taken to reach that node
        Queue<int[]> minHeap = new PriorityQueue<>((a,b) -> a[1] - b[1]);

        // put the source into the minHeap
        minHeap.add(new int [] {k, 0});
        //while minHeap is not empty or visited set size = n, when popping from heap record the time and that is your maxTime
        int maxTime = 0;
        Set<Integer> visited = new HashSet<>();
        while(!minHeap.isEmpty()){
            int[] pair1 = minHeap.poll();
            int node1 = pair1[0];
            int time1 = pair1[1];
            if(visited.contains(node1)){
                continue;
            }
            maxTime = Math.max(maxTime, time1);
            visited.add(node1);
            List<int[]> neighbors = adjacencyList.get(node1);
            if(neighbors == null){
                continue;
            }
            for(int [] pair2 : neighbors){
                int node2 = pair2[0];
                int time2 = pair2[1];
                if(!visited.contains(node2)) {
                    minHeap.add(new int [] {node2, time2 + time1});
                }
            }
        }
        return visited.size() == n ? maxTime: -1;
    }
}
