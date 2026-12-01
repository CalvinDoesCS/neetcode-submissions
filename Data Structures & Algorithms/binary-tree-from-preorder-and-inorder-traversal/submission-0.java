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
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if(preorder.length == 0){
            return null;
        }
        
        TreeNode root = new TreeNode(preorder[0]);
        int mid = 0;
        // Find the mid parition for the inorder
        for(int i = 0; i < inorder.length; i++){
            if(preorder[0] == inorder[i]){
                mid = i;
                break;
            }
        }
        //Create parition of left and right 
        int[] leftArrayP = new int[mid];
        int[] leftArrayI = new int[mid];
        int[] rightArrayP = new int[preorder.length - 1 - mid];
        int[] rightArrayI = new int[preorder.length - 1 - mid];

        for(int i = 0; i < mid; i++){
            leftArrayI[i] = inorder[i];
            leftArrayP[i] = preorder[i+1];
        }

        for(int i = 0; i < preorder.length - 1 - mid; i++){
            rightArrayI[i] = inorder[i + mid + 1];
            rightArrayP[i] = preorder[i + mid + 1];
        }

        root.left = buildTree(leftArrayP, leftArrayI );
        root.right = buildTree(rightArrayP, rightArrayI );

        return root;
    }
}
