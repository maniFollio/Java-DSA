public class lc701_insertIntoBST {
    class TreeNode {
        TreeNode left;
        TreeNode right;
        int val;

        TreeNode(int data) {
            this.val = data;
            left = null;
            right = null;
        }
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            root = new TreeNode(val);
            return root;
        }

        if (val > root.val) {
            root.right = insertIntoBST(root.right, val);
        } else {
            root.left = insertIntoBST(root.left, val);
        }
        return root;
    }
}
