/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        if (!isLeaf(root)) {
            res.add(root.data);
        }
        left(root.left, res);
        Leaves(root, res);
        right(root.right, res);
        return res;
    }

    public boolean isLeaf(Node node) {
        return node != null && node.left == null && node.right == null;
    }

    public void left(Node cur, ArrayList<Integer> res) {
        while (cur != null) {
            if (!isLeaf(cur)) {
                res.add(cur.data);
            }
            if (cur.left != null) {
                cur = cur.left;
            } else {
                cur = cur.right;
            }
        }
    }

    public void Leaves(Node cur, ArrayList<Integer> res) {
        if (cur == null) {
            return;
        }
        if (isLeaf(cur)) {
            res.add(cur.data);
            return;
        }
        Leaves(cur.left, res);
        Leaves(cur.right, res);
    }

    public void right(Node cur, ArrayList<Integer> res) {
        ArrayList<Integer> temp = new ArrayList<>();
        while (cur != null) {
            if (!isLeaf(cur)) {
                temp.add(cur.data);
            }
            if (cur.right != null) {
                cur = cur.right;
            } else {
                cur = cur.left;
            }
        }
        for (int i = temp.size() - 1; i >= 0; i--) {
            res.add(temp.get(i));
        }
    }
}