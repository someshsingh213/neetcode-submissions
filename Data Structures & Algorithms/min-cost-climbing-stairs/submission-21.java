class Solution {

    int[] cost;
    Map<Integer, Integer> dfsMap;
    public int minCostClimbingStairs(int[] cost) {
        dfsMap = new HashMap<>();
        this.cost=cost;
        return Math.min(dfs(0), dfs(1));
    }

    int dfs(int i) {
        if(i >= cost.length) {
            return 0;
        }

        if(dfsMap.get(i)!=null){
            return dfsMap.get(i);
        }

        dfsMap.put(i, cost[i] + Math.min(dfs(i+2), dfs(i+1)));
        return dfsMap.get(i);
    }
}
