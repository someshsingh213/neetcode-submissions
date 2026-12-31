class Solution {
    Map<String, Integer> dp;
    int [] prices;
    public int maxProfit(int[] prices) {
        this.prices = prices;
        this.dp = new HashMap<>();
        return Math.max(dfs("doNothing", 0, false), dfs("buy", 0, false));
    }

    int dfs(String label, int i, boolean isOwning){
        if(i >= prices.length){
            return 0;
        }

        String key = label + "," + i + "," + isOwning;
        if(dp.get(key)!=null){
            return dp.get(key);
        }

        int c;
        if(label.equals("doNothing")) {
            int a = dfs("doNothing", i+1, isOwning);
            int b;
            if(isOwning) {
                b = dfs("sell", i+1, isOwning);
            } else {
                b = dfs("buy", i+1, isOwning);
            }
            c = Math.max(a, b);
        } else if (label.equals("buy")) {
            int a = -1 * prices[i] + dfs("doNothing", i+1, true);
            int b = -1*prices[i] + dfs("sell", i+1, true);
            c = Math.max(a,b);
        } else {
            int a = prices[i] + dfs("doNothing", i+1, false);
            int b = prices[i] + dfs("buy", i+2, false);
            c = Math.max(a,b);
        }

        dp.put(key, c);
        return c;
    }
}
