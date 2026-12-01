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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // if(root == null || p == null || q == null){
        //     return null;
        // }
        // //Left Subtree
        // if (Math.max(p.val, q.val) < root.val) {
        //     return lowestCommonAncestor(root.left, p, q);
        // //Right subtree
        // } else if (Math.min(p.val, q.val) > root.val) {
        //     return lowestCommonAncestor(root.right, p, q);
        // // if in separate tree then its the root
        // } else {
        //     return root;
        // }

        TreeNode cur = root;
        
        while (cur != null) {
            // Right Subtreee
            if (p.val > cur.val && q.val > cur.val) {
                cur = cur.right;
            // Left Subtreee
            } else if (p.val < cur.val && q.val < cur.val) {
                cur = cur.left;
            // Current Node since the p and q are in separate subtrees
            } else {
                return cur;
            }
        }
        return null;


    }

}
