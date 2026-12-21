class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        //sort 
        Arrays.sort(nums);
        //look at this as -nums[i] = nums[j] + nums[k];

        //loop through nums to get different values of nums[i]
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i<nums.length; i++){
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            
            int l = i+1;
            int r = nums.length - 1;

            while(l < r) {
                if(-1*nums[i] == nums[l]+nums[r]){
                    List<Integer> subList = new ArrayList<>();
                    subList.add(nums[i]);
                    subList.add(nums[l]);
                    subList.add(nums[r]);
                    res.add(subList);
                    l++;
                    while(l <nums.length && nums[l] == nums[l-1]){
                    l++;
                }
                    r--;
                } else if (-1*nums[i] > nums[l]+nums[r]) {
                    l++;
                    while(l <nums.length && nums[l] == nums[l-1]){
                    l++;
                }
                } else {
                    r--;
                }
                
            }

        }
        //then start l at next number and r at the left and then come back forward as needed so O(n^2) time and O(1) space
        return res;
    }
}
