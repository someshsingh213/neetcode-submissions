class KthLargest {

    Queue<Integer> minHeap;
    int k;
    // time O(nlogk), /space = O(k)
    public KthLargest(int k, int[] nums) {
         minHeap = new PriorityQueue<>();
         this.k = k;
         for(int i = 0; i<nums.length; i++){
            if((minHeap.size() == k)){
                if(!(minHeap.peek() >= nums[i])){
                    minHeap.poll();
                } else {
                    break;
                }
                
            } 
            minHeap.offer(nums[i]);
         }
    }
    
    //O(logk) time
    public int add(int val) {
        if((minHeap.size() == k)){
                if(!(minHeap.peek() >= val)){
                    minHeap.poll();
                } else {
                    return minHeap.peek();
                }}
       minHeap.offer(val);
       return minHeap.peek();
    }
}
