class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> charFreq = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }

        for(int i = 0; i<s.length(); i++) {
            if(charFreq.get(s.charAt(i))!=null){
                charFreq.put(s.charAt(i), charFreq.get(s.charAt(i)) + 1);
            } else {
                charFreq.put(s.charAt(i), 1);
            }

             if(charFreq.get(t.charAt(i))!=null){
                 charFreq.put(t.charAt(i), charFreq.get(t.charAt(i)) - 1);
            } else {
                charFreq.put(t.charAt(i), -1);
            }
        }

        for(char key: charFreq.keySet()) {
            if(charFreq.get(key)!=0){
                return false;
            }
        }

        return true;
    }
}
