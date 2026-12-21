class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map <Character, Integer>, List<String>> mainMap = new HashMap<>();
        for(int i = 0; i<strs.length; i++){
            String currStr = strs[i];
            Map <Character, Integer> currMap = new HashMap<>();
            for(char ch: currStr.toCharArray()){
                if(currMap.containsKey(ch)){
                    currMap.put(ch, currMap.get(ch)+1);
                } else {
                    currMap.put(ch, 1);
                }
            }
            if(mainMap.containsKey(currMap)){
                
            } else {
                mainMap.put(currMap, new ArrayList<>());
            }
            mainMap.get(currMap).add(currStr);
        }

        List<List<String>> res = new ArrayList<>();
        for(List<String> list: mainMap.values()){
            res.add(list);
        }

        return res;
    }
}
