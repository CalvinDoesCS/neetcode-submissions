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
    public int goodNodes(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE);
    }
    public int dfs(TreeNode curr, int max){

        if(curr == null){
            return 0;
        }

        int leftGoodNodes = dfs(curr.left, Math.max(max, curr.val));
        int rightGoodNodes = dfs(curr.right, Math.max(max, curr.val));

        if(curr.val >= max){
            return leftGoodNodes + rightGoodNodes + 1;
        }
        return leftGoodNodes + rightGoodNodes;
    }
}
