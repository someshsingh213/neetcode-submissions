class TreeNode {
    char ch;
    Map<Character, TreeNode> children;
    boolean isEnd;
    public TreeNode(char ch, Map<Character, TreeNode> children, boolean isEnd) {
        this.ch = ch;
        this.children = children;
        this.isEnd = isEnd;
    }
}

class PrefixTree {

    TreeNode root;
    public PrefixTree() {
         root = new TreeNode('1', new HashMap<>(), false);
    }

    public void insert(String word) {
        TreeNode curr = root;
        for(int i = 0; i<word.length(); i++){
            char ch = word.charAt(i);
            if(curr.children.containsKey(ch)){
                curr = curr.children.get(ch);
            } else {
                TreeNode newNode = new TreeNode(ch, new HashMap<>(), false);
                curr.children.put(ch, newNode);
                curr = newNode;
            }
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        TreeNode curr = root;
        for(int i = 0; i<word.length(); i++){
            char ch = word.charAt(i);
            if(curr.children.containsKey(ch)){
                curr = curr.children.get(ch);
            } else {
                return false;
            }
        }
        return curr.isEnd;
    }

    public boolean startsWith(String prefix) {
        TreeNode curr = root;
        for(int i = 0; i<prefix.length(); i++){
            char ch = prefix.charAt(i);
            if(curr.children.containsKey(ch)){
                curr = curr.children.get(ch);
            } else {
                return false;
            }
        }
        return true;
    }
}
