public class lc124_BinaryTreeMaximumPathSum {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.left = null;
            this.right = null;
            this.val = data;
        }
    }

    int maxSum = Integer.MAX_VALUE;

    public int maxPathSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        helperFun(root);
        return maxSum;
    }

    int helperFun(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = Math.max(0, helperFun(root.left));
        int right = Math.max(0, helperFun(root.right));
        maxSum = Math.max(maxSum, root.val + left + right);
        return root.val + Math.max(left, right);
    }
}
