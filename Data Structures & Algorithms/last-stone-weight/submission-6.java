class Solution {
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b-a); 
        for(int i = 0; i<stones.length; i++){
            maxHeap.offer(stones[i]);
        }

        while(maxHeap.size() >=2) {
            int a = maxHeap.poll();
            int b = maxHeap.poll();

            if(a==b){

            } else {
                if(a>b){
                    maxHeap.offer(a-b);
                } else {
                    maxHeap.offer(b-a);
                }
            }
        }

        if(maxHeap.size() == 1){
            return maxHeap.poll();
        } else {
            return 0;
        }
    }
}
