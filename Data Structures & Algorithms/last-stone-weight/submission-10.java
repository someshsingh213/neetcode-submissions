class Solution {
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> maxHeap = new PriorityQueue<>((a,b)->b-a);
        for(int stone : stones){
            maxHeap.offer(stone);
        }

        while(maxHeap.size()>1){
            int heaviest = maxHeap.poll();
            int secondHeaviest = maxHeap.poll();

            if(heaviest-secondHeaviest != 0){
                maxHeap.offer(heaviest-secondHeaviest);
            }
        }

        if(maxHeap.size() == 0){
            return 0;
        } else {
            return maxHeap.poll();
        }
    }
}
