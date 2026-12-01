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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Stack<TreeNode> stackP = new Stack<>();
        Stack<TreeNode> stackQ = new Stack<>();
        if (p == null && q == null) {
            return true;
        }
        stackP.push(p);
        stackQ.push(q);
        while(!stackP.empty()){

            if( (p == null && q != null) || (p != null && q == null)){
                return false;
            }

            TreeNode temp1 = stackP.pop();
            TreeNode temp2 = stackQ.pop();

            if(temp1.val != temp2.val){
                return false;
            }

            if(temp1.right != null && temp2.right != null){
                stackP.add(temp1.right);
                stackQ.add(temp2.right);
            } 
            else if(temp1.right == null && temp2.right == null){
                
            }else{
                return false;
            }

            if(temp1.left != null && temp2.left != null){
                stackP.add(temp1.left);
                stackQ.add(temp2.left);
            }
            else if(temp1.left == null && temp2.left == null){

            }
            else{
                return false;
            }
       


        }
        return true;
    }
}
