class TrieNode {
    Map<Character, TrieNode> children;
    boolean isEnd;
     public TrieNode () {
        children = new HashMap<>();
        isEnd = false;
     }
}

class WordDictionary {
    TrieNode trie;
    String word;
    public WordDictionary() {
        trie = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = trie;
        for(int i = 0; i<word.length(); i++){
            char ch = word.charAt(i);
            if(curr.children.containsKey(ch)){
            } else {
                curr.children.put(ch, new TrieNode());
            }
            curr = curr.children.get(ch);
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        this.word = word;
        return search(0, trie);
    }

    public boolean search(int index, TrieNode node){
        TrieNode curr = node;
        for(int i = index; i<word.length(); i++){
            char ch = word.charAt(i);
            if(curr.children.containsKey(ch)){
                curr = curr.children.get(ch);
            } else if (ch == '.') {
                Map<Character, TrieNode> children = curr.children;
                for(TrieNode child: children.values()){
                    if(search(i+1,child)){
                        return true;
                    }
                }
                return false;
            } else {
                return false;
            }
        }
        return curr.isEnd;
    }
}
