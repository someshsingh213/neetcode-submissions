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
    boolean balanced;
    public boolean isBalanced(TreeNode root) {
        balanced = true;
        dfs(root);
        
        return balanced;
    }

    int dfs(TreeNode node){
        if(node == null){
            return 0;
        }

        int leftH = dfs(node.left);
        int rightH = dfs(node.right);

        if(Math.abs(leftH-rightH) > 1){
            balanced = false;
        }
        return 1 + Math.max(leftH, rightH);
    }
}
