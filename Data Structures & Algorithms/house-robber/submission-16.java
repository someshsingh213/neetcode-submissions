class Solution {
    //dfs(i), map(i) = starting from i how much money I can max make
    Map<Integer, Integer> map;
    int max;
    int[] nums;
    public int rob(int[] nums) {
        map = new HashMap<>();
        max = 0;
        this.nums = nums;
        return dfs(0);
        
    }

    int dfs(int i){
        if(i >= nums.length){
            return 0;
        }

        if(map.get(i)!=null){
            return map.get(i);
        }

        //select i
        int a = nums[i] + dfs(i+2);

        //not select i
        int b = dfs(i+1);
        map.put(i, Math.max(a,b));

        return Math.max(a,b);
    }
}
