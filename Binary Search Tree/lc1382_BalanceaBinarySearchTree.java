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

    List<Integer> list = new ArrayList<>();

    public TreeNode balanceBST(TreeNode root) {
        inOrder(root);
        return helperFun(0, list.size() - 1);
    }

    TreeNode helperFun(int start, int end) {
        if (start > end) {
            return null;
        }
        int mid = (start + end) / 2;
        TreeNode root = new TreeNode(list.get(mid));
        root.left = helperFun(start, mid - 1);
        root.right = helperFun(mid + 1, end);
        return root;
    }

    void inOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        list.add(root.val);
        inOrder(root.right);
    }
}
