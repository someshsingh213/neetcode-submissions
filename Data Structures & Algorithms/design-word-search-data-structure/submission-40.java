class TreeNode {
    char val;
    Map<Character, TreeNode> children;
    boolean isEnd;
    public TreeNode(char ch, boolean isEnd) {
        val = ch;
        children = new HashMap<>();
        this.isEnd = isEnd;
    }
}
class WordDictionary {
    TreeNode trie;
    String word;
    public WordDictionary() {
        trie = new TreeNode('a', false);
        word = null;
    }

    public void addWord(String word) {
        TreeNode curr = trie;
        for(int i = 0; i<word.length(); i++){
            if(curr.children.containsKey(word.charAt(i))){
                
            } else {
                curr.children.put(word.charAt(i), new TreeNode(word.charAt(i), false));

            }
            curr = curr.children.get(word.charAt(i));
            if(i == word.length() - 1){
                curr.isEnd = true;
            }
        }
    }

    public boolean search(String word) {
        this.word = word;
        return dfs(0, trie);
    }

    boolean dfs(int j, TreeNode node){
        for(int i = j; i<word.length(); i++){
            char ch = word.charAt(i);
            if(ch == '.'){
                for(TreeNode child: node.children.values()){
                    if(dfs(i+1, child) == true){
                        return true;
                    }
                }
                return false;
            } else if (node.children.containsKey(ch)){
                node = node.children.get(ch);
            } else {
                return false;
            }

            // if(i == word.length() - 1){
            //     if(node.isEnd){
            //         return true;
            //     }
            // }
        }

        return node.isEnd;

    }


}
