class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;
        int max = 0;
        Set<Character> sequence = new HashSet<>();
        while(r < s.length() && l <= r) {
           while(sequence.contains(s.charAt(r))){
            sequence.remove(s.charAt(l));
            l++;
           }
           sequence.add(s.charAt(r));
           max = Math.max(max, r-l+1);
           r++;
        }

        return max;
    }
}
