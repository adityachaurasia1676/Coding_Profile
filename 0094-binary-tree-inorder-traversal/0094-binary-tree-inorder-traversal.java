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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list =  new ArrayList<>() ;
        Stack<TreeNode> st = new Stack<>() ;
        
        TreeNode cur = root ;
        while(cur != null || !st.isEmpty()){
            while(cur != null){
                st.push(cur) ;
                cur = cur.left ;
            }
            cur = st.pop() ;
            list.add(cur.val) ;
            cur = cur.right ;
        }
        return list ;
    }
}

// public void preorder(TreeNode root,List<Integer> list){
//         if(root == null){
//             return  ;
//         }
//         preorder(root.left, list) ;
//         list.add(root.val) ;
//         preorder(root.right,list) ;
//     }