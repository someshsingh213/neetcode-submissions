class Solution {
    public int jump(int[] nums) {
        int res = 0;
        int l = 0; 
        int r = 0;

        
        
            while(l<=r && r<nums.length-1) {
                
                int farthest = l+nums[l];
                
                for(int i = l; i<=r; i++){
                    farthest = Math.max(farthest, i+nums[i]);
                    
                }
                res++;
                
                l = r + 1;
                r = farthest;
            }
        

        return res;
    }
}
