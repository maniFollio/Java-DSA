public class lc98_ValidateBinarySearchTree {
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

    public boolean isValidBST(TreeNode root) {
        return helperFun(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    boolean helperFun(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }
        if (node.val <= min || node.val >= max) {
            return false;
        }
        boolean left = helperFun(node.left, min, node.val);
        boolean right = helperFun(node.right, node.val, max);
        return left && right;
    }
}
