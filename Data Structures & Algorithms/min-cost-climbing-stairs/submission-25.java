class Solution {

    Map<Integer, Integer> minCostFromI;
    int[] cost;
    public int minCostClimbingStairs(int[] cost) {
        this.cost = cost;
        //create a hashmap for cache, where cache[i] is the cost from ith floor
        minCostFromI = new HashMap<>();
        return Math.min(dfs(0), dfs(1));
    }

    int dfs(int i){
        if(i >= cost.length){
            return 0;
        }

        //if in cache return
        if(minCostFromI.containsKey(i)){
            return minCostFromI.get(i);
        }


        //jump1
        int jump1 = cost[i] + dfs(i+1);
        //jump2
        int jump2 = cost[i] + dfs(i+2);
        // return min of jump 1 and jump 2
        minCostFromI.put(i, Math.min(jump1, jump2));
        return Math.min(jump1, jump2);
    }
}
