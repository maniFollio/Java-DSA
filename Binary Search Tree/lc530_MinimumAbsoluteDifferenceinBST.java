public class lc530_MinimumAbsoluteDifferenceinBST {
    int min = Integer.MAX_VALUE;
    TreeNode prev = null;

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

    public int getMinimumDifference(TreeNode root) {
        inOrder(root);
        return min;
    }

    void inOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        if (prev != null) {
            min = Math.min(min, root.val - prev.val);
        }
        prev = root;
        inOrder(root.right);
    }
}
