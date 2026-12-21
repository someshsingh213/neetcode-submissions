class Solution {
    public int characterReplacement(String s, int k) {
        //create a hashmap of characters to number
        int l = 0;
        
        int max = 0;
        int res = 0;
        Map<Character, Integer> map = new HashMap<>();
        for(int r = 0; r<s.length(); r++){
            if(map.containsKey(s.charAt(r))){
                map.put(s.charAt(r), map.get(s.charAt(r)) + 1);
            } else {
                map.put(s.charAt(r), 1);
            }
            max = Math.max(max, map.get(s.charAt(r)));

            if(r-l+1 - max <= k){
                res = Math.max(res, r-l+1);
            } else {
                while(r-l+1 - max > k && l<=r) {
                    map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                    l++;
                }
            }
        }

        return res;
    }
}
