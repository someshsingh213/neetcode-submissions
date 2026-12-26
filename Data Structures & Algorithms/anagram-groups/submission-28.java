class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> map = new HashMap<>();
        for(int i = 0; i<strs.length; i++){
            Map<Character, Integer> key = new HashMap<>();
            for(char ch: strs[i].toCharArray()){
                if(key.containsKey(ch)){
                    key.put(ch, key.get(ch)+1);
                } else {
                    key.put(ch, 1);
                }
            }
            if(!map.containsKey(key)){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(strs[i]);
        }

        List<List<String>> res = new ArrayList<>();
        for(List<String> subList: map.values()){
            res.add(subList);
        }

        return res;
    }
}
