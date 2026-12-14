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
    private int max = Integer.MIN_VALUE ;
    public int maxPathSum(TreeNode root) {
        maxGain(root) ;
        return max ;
    }
    public int maxGain(TreeNode node){
        if(node == null){
            return 0 ;
        }
        int leftGain = Math.max(maxGain(node.left), 0) ;
        int rightGain = Math.max(maxGain(node.right),0) ;

        int path = node.val + leftGain + rightGain ;
        max = Math.max(max, path) ;

        return node.val + Math.max(leftGain, rightGain);
    }
}