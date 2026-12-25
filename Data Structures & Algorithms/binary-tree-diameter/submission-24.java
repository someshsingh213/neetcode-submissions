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
    int diameter;
    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        dfs(root);
        return diameter;
    }

    //height
    int dfs(TreeNode node){
        if(node == null){
            return 0;
        }

        int leftH = dfs(node.left);
        int rightH = dfs(node.right);
        diameter = Math.max(diameter,leftH + rightH);
        return 1 + Math.max(leftH, rightH);
    }
}
