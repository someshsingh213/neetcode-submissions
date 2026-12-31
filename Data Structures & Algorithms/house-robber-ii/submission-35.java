class Solution {
    Map<String, Integer> dp;
    int [] nums;
    public int rob(int[] nums) {
        dp = new HashMap<>();
        this.nums = nums;
        if(nums.length == 1) {
            return nums[0];
        }
        return Math.max(dfs(0, nums.length - 2, 0), dfs(1, nums.length-1, 0));
    }

    int dfs(int i, int last,int amount){
        if(i > last){
            return 0;
        }
        String key = last + "," + i;
        if(dp.get(key)!=null){
            return dp.get(key);
        }

        //rob i
        int a = nums[i] + dfs(i+2, last, nums[i] + amount);
        //don't rob i
        int b = dfs(i+1, last, amount);

        dp.put(key, Math.max(a,b));

        return dp.get(key);
    }
}
