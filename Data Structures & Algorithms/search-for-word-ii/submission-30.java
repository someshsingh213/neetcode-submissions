class TrieNode {
    boolean isEnd;
    Map<Character, TrieNode> children;
    public TrieNode() {
        isEnd = false;
        children = new HashMap<>();
    }
}
class Solution {
    TrieNode trie;
    List<String> res;
    char [][] board;
    // Set<String> wordSet;
    public List<String> findWords(char[][] board, String[] words) {
        //put the items in the list of words in trie
        trie = new TrieNode();
        this.board = board;
        // wordSet = new HashSet<>();
        for(int i = 0; i<words.length; i++){
            // wordSet.add(words[i]);
            TrieNode curr = trie;
            String word = words[i];
            for(char ch: word.toCharArray()){
                if(!curr.children.containsKey(ch)){
                    curr.children.put(ch, new TrieNode());
                }
                curr = curr.children.get(ch);
            }
            curr.isEnd = true;
        }

        //on each character, check if it is in trie and mobve the trie forward and put tht character in visited, and do this for each letter so in a forloop and you should be able to do it.. 
        res = new ArrayList<>();
        for(int i = 0; i<board.length; i++){
            for(int j = 0; j<board[i].length; j++){
                dfs(i, j, trie, "", new HashSet<>());
            }
        }
        return res;


    }

    void dfs(int i, int j, TrieNode node, String currWord, Set<String> visited){
        char ch = board[i][j];
        if(!node.children.containsKey(ch)){
            return;
        }
        currWord = currWord + ch;
        node = node.children.get(ch);
        if(node.isEnd){
            res.add(currWord);
            node.isEnd = false;
            // return;
        }
        
        
            //top
            visited.add(i+","+j);
            if(i-1>=0 && !visited.contains((i-1)+","+j)){
                dfs(i-1, j, node, currWord, visited);
            }
            //right
            if(j+1<=board[i].length-1 && !visited.contains((i)+","+(j+1))){
                dfs(i, j+1, node, currWord, visited);
            }
            //down
            if(i+1<=board.length -1 && !visited.contains((i+1)+","+j)){
                dfs(i+1, j, node, currWord, visited);
            }
            //left
            if(j-1>=0 && !visited.contains((i)+","+(j-1))){
                dfs(i, j-1, node, currWord, visited);
            }

            visited.remove(i+","+j);
        }
    }

