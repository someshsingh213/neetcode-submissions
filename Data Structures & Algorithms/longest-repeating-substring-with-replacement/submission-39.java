class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int r = 0;
        int max = 0;
        int maxF = 0;

        Map<Character, Integer> map = new HashMap<>();
        while(r>=l && r<=s.length()-1){
            if(map.containsKey(s.charAt(r))){
                map.put(s.charAt(r), map.get(s.charAt(r)) + 1);
            } else {
                map.put(s.charAt(r), 1);
            }
            maxF = Math.max(maxF, map.get(s.charAt(r)));
            if(r-l+1 - maxF <= k){
                max = Math.max(max, r-l+1);
            } else {
                while (r-l+1 - maxF > k){
                    map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                    l++;
                    // recompute the true max frequency in the window
                    maxF = 0;
                    for (int count : map.values()) {
                        maxF = Math.max(maxF, count);
                    }
                }
            }
            r++;
            
        }

        return max;
    }
}
