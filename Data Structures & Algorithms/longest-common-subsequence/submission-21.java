class Solution {

    Map<String, Integer> dp;
    String text1;
    String text2;
    public int longestCommonSubsequence(String text1, String text2) {
        dp = new HashMap<>();
        this.text1 = text1;
        this.text2 = text2;
        return dfs(0,0);
    }

    int dfs(int i, int j){
        if(i>=text1.length() || j >=text2.length()){
            return 0;
        }

        String key = i + "," + j;
        if(dp.get(key)!=null){
            return dp.get(key);
        }

        if(text1.charAt(i) == text2.charAt(j)){
            dp.put(key, 1 + dfs(i+1, j+1));
        } else {
            dp.put(key, Math.max(dfs(i+1, j), dfs(i, j+1)));
        }

        return dp.get(key);
    }
}
