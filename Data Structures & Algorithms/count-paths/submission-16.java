class Solution {
    Map<String, Integer> dp;
    int m;
    int n;
    int res;
    public int uniquePaths(int m, int n) {
        dp = new HashMap<>();
        res = 0;
        this.m = m;
        this.n = n;
        return dfs(0,0);
    }

    int dfs(int i, int j){
        if(i>=m || j>=n){
            return 0;
        }

        if(i == m-1 && j == n-1){
            return 1;
        }

        if(dp.containsKey(i+","+j)){
            return dp.get(i+","+j);
        } else {
            int sum = 0;
            if(i+1<m){
                sum = sum + dfs(i+1,j);
            }
            if(j+1<n){
                sum = sum + dfs(i,j + 1);
            }
            dp.put(i+","+j, sum);
            return dp.get(i+","+j);
        }
    }
}
