/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    Map<TreeNode, Boolean> map;
    public boolean isBalanced(TreeNode root) {
        map = new HashMap<>();
        dfs(root);
        for(boolean x : map.values()){
            if(!x){
                return false;
            }
        }
        return true;
    }

    int dfs(TreeNode node){
        if(node == null){
            return 0;
        }

        int leftH = dfs(node.left);
        int rightH = dfs(node.right);

        if(Math.abs(leftH-rightH) > 1){
            map.put(node, false);
        } else {
            map.put(node, true);
        }
        return 1 + Math.max(leftH, rightH);
    }
}
