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
        Queue<TreeNode> q1 = new LinkedList<>() ;
        Queue<TreeNode> q2 = new LinkedList<>() ;
        return sol(q1, q2, p, q) ;
    }
    public boolean sol(Queue<TreeNode> q1, Queue<TreeNode> q2, TreeNode p, TreeNode q){
        q1.offer(p) ;
        q2.offer(q) ;

        while(!q1.isEmpty()){
            TreeNode r1 = q1.poll() ;
            TreeNode r2 = q2.poll() ;

            if(r1 == null && r2 == null){
                continue ;
            }
            if(r1 == null || r2 == null || r1.val != r2.val){
                return false ;
            }
            q1.offer(r1.left) ;
            q2.offer(r2.left) ;
            q1.offer(r1.right) ;
            q2.offer(r2.right) ;
        }
        return true ;
    }
}