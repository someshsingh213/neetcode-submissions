class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        Set<Character> seq = new HashSet<>();
        for(int i = 0; i<s.length(); i++){
            for(int j = i; j <s.length(); j++){
                if(seq.contains(s.charAt(j))){
                    break;
                }
                seq.add(s.charAt(j));
            }
            maxLength = Math.max(maxLength, seq.size());
            seq = new HashSet<>();
        }
        return maxLength;
    }
}
