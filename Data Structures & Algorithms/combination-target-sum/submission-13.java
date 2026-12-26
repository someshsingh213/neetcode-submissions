class Solution {
    List<List<Integer>> res;
    List<Integer> currList;
    int [] nums;
    int target;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        currList = new ArrayList<>();
        this.nums = nums;
        this.target = target;
        Arrays.sort(nums);
        dfs(0, 0);
        return res;
        //sort
        //choose i or not choose i, don't increment i
        //in not choose i, go to the next i and repear the process.
        //stop when sum is greater than or equal to target

    }

    void dfs(int i, int sum){
        if(i>=nums.length){
            return;
        }

        if(sum > target){
            return;
        }

        if(sum == target){
            res.add(new ArrayList<>(currList));
            return;
        }

        //choose i
        currList.add(nums[i]);
        dfs(i, sum+nums[i]);

        //don't choose i
        currList.removeLast();
        dfs(i+1, sum);
    }
}
