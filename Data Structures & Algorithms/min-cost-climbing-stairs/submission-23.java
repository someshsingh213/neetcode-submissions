class Solution {
    Map<Integer, Integer> costFromI;
    int [] cost;
    public int minCostClimbingStairs(int[] cost) {
        costFromI = new HashMap<>();
        this.cost = cost;
        return Math.min(dfs(0), dfs(1));
    }

    int dfs(int i){
        if(i >= cost.length){
            return 0;
        }

        if(costFromI.get(i)!=null){
            return costFromI.get(i);
        }

        costFromI.put(i, cost[i] + Math.min(dfs(i+1), dfs(i+2)));
        return costFromI.get(i);
    }
}
