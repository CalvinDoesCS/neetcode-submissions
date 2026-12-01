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
    public int kthSmallest(TreeNode root, int k) {
        int[] j = new int[1];
        j[0] = k;
        int[] ans = new int[1];
        dfs(root, j,ans);
        return ans[0];
    }
    public void dfs(TreeNode root, int[] k, int[] ans){
        if(root == null){
            return;
        }
        dfs(root.left, k, ans);

        k[0] = k[0] - 1;
        if(k[0] == 0){
            ans[0] = root.val;
            return;
        }
       

        dfs(root.right, k, ans);

                
     

    }
}
