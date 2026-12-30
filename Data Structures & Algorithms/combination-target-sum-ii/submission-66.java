class Solution {
    List<List<Integer>> res;
    int [] candidates;
    int target;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        this.candidates = candidates;
        this.target = target;
        res = new ArrayList<>();
        Arrays.sort(this.candidates);
        dfs(0, new ArrayList<>(), 0);
        return res;
    }

    void dfs(int i, List<Integer> subList, int curSum) {
        if(curSum == target){
            res.add(new ArrayList<>(subList));
            return;
        }

        if(curSum > target){
            return;
        }

        // while(i > 0 && i<candidates.length && candidates[i] == candidates[i-1]){
        //     i++;
        // }

        if(i>=candidates.length){
            return;
        }

        

        //choose i
        subList.add(candidates[i]);
        dfs(i+1, subList, curSum + candidates[i]);
        subList.removeLast();
        while (i + 1 < candidates.length && candidates[i] == candidates[i + 1]) {
    i++;
}

        
        dfs(i+1, subList, curSum);
        
       
        
        
        
        //don't choose i
    }


}
