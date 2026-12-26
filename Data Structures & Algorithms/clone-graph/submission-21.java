/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> oldToNew;
    public Node cloneGraph(Node node) {
        oldToNew = new HashMap<>();
        dfs(node);
        return oldToNew.get(node);
    }

    Node dfs(Node node){
        if(node == null){
            return null;
        }

        if(oldToNew.get(node)!=null){
            return oldToNew.get(node);
        }

        Node newNode = new Node(node.val, new ArrayList<>());
        oldToNew.put(node, newNode);
        for(Node neighbor: node.neighbors){
            newNode.neighbors.add(dfs(neighbor));
        }
        return newNode;
    }
}