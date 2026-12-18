class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        for(int i = 0; i<nums.length; i++){
            if(i!= 0 && nums[i] == nums[i-1]){
                continue;
            }
            int l = i+1;
            int r = nums.length - 1;
            while(l<r){
                if(nums[l] + nums[r] == -1*nums[i]) {
                    List<Integer> subList = new ArrayList<>();
                    subList.add(nums[l]);
                    subList.add(nums[r]);
                    subList.add(nums[i]);
                    list.add(subList);
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                } else if(nums[l] + nums[r] > -1*nums[i]) {
                    r--;
                } else {
                    l++;
                }
            }
        }
        return list;
    }
}
