class Solution {
    List<List<Integer>> list;
    int [] nums;
    public List<List<Integer>> subsets(int[] nums) {
        this.nums = nums;
        list = new ArrayList<>();
        List<Integer> subList = new ArrayList<>();
        dfs(0, subList);
        return list;
    }

    void dfs(int i, List<Integer> subList) {
        if(i>= nums.length){
            list.add(new ArrayList<>(subList));
            return;
        }

        //select i
        subList.add(nums[i]);
        dfs(i+1,subList);

        //not select i
        subList.removeLast();
        dfs(i+1,subList);
        
    }
}
