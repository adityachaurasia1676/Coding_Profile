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
    public int findSecondMinimumValue(TreeNode root) {
        Stack<TreeNode> st = new Stack<>() ;
        List<Integer> list = new ArrayList<>() ;
        TreeNode cur = root ;

        while(cur != null || !st.isEmpty()){
        while(cur != null){
            st.push(cur) ;
           cur =  cur.left ;
        }
            cur = st.pop() ;
            list.add(cur.val) ;
            cur = cur.right ;
        }
        List<Integer> sorted = list.stream().distinct().sorted().toList() ;
        if(sorted.size() < 2){
            return -1 ;
        }
        return sorted.get(1) ;
    }
}