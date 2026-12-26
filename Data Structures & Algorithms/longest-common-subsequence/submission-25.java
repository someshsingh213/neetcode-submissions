class Solution {
    Map<String, Integer> map;
    String text1;
    String text2;
    public int longestCommonSubsequence(String text1, String text2) {
        map = new HashMap<>();
        this.text1=text1;
        this.text2=text2;
        return dfs(0,0);
    }

    int dfs(int i, int j){
        if(i >= text1.length() || j>= text2.length()){
            return 0;
        }

        String key = i + ","+ j;
        if(map.get(key)!=null){
            return map.get(key);
        }

        if(text1.charAt(i) == text2.charAt(j)){
            return 1 + dfs(i+1,j+1);
        } 

        map.put(key, Math.max(dfs(i+1, j), dfs(i, j+1)));
        return map.get(key);
    }
}
