class Solution {
    List<List<Integer>> result;
    int len;
    int[] nums;
    public List<List<Integer>> subsets(int[] nums) {
        result = new ArrayList<>();
        len = nums.length;
        this.nums = nums;
        dfs(0, new HashSet<>());
        return result;

    }

    void dfs(int i, Set<Integer> subList){
        if(i>= len){
            result.add(new ArrayList<>(subList));
            return;
        }

        //choose i
        subList.add(nums[i]);
        dfs(i+1, subList);

        //not choose i
        subList.remove(nums[i]);
        dfs(i+1, subList);
    }
}
