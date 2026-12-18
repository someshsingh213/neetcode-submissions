class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int maxLen = 0;
        int l = 0;
        int r = 0;

        while(l <= r && r < s.length()) {
            while(l < r && set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
            maxLen = Math.max(maxLen, set.size());
            r++;
        }

        return maxLen;
    }
}
