import java.util.ArrayList;
import java.util.List;

public class lc1382_BalanceaBinarySearchTree {
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.val = data;
            left = null;
            right = null;
        }
    }

    public TreeNode balanceBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inOrder(root, list);
        return helperFun(list, 0, list.size() - 1);
    }

    TreeNode helperFun(List<Integer> list, int start, int end) {
        if (start > end) {
            return null;
        }
        int mid = (start + end) / 2;
        TreeNode root = new TreeNode(list.get(mid));
        root.left = helperFun(list, start, mid - 1);
        root.right = helperFun(list, mid + 1, end);
        return root;
    }

    void inOrder(TreeNode root, List<Integer> res) {
        if (root == null) {
            return;
        }
        inOrder(root.left, res);
        res.add(root.val);
        inOrder(root.right, res);
    }
}
