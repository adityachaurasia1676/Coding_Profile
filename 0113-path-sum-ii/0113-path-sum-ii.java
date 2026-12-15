import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        dfs(root, targetSum, new ArrayList<>(), res);
        return res;
    }

    public void dfs(TreeNode node, int rem, List<Integer> cur, List<List<Integer>> res) {
        if (node == null) {
            return;
        }

        cur.add(node.val);
        rem -= node.val;

        if (node.left == null && node.right == null && rem == 0) {
            res.add(new ArrayList<>(cur));
        } else {
            dfs(node.left, rem, cur, res);
            dfs(node.right, rem, cur, res);
        }

        cur.remove(cur.size() - 1);
    }
}