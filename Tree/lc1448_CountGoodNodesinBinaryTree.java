public class lc1448_CountGoodNodesinBinaryTree {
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

    public int goodNodes(TreeNode root) {
        return countGoodNodes(root, Integer.MIN_VALUE);
    }

    private int countGoodNodes(TreeNode root, int crrMax) {
        if (root == null) {
            return 0;
        }
        int maxCount = 0;
        if (root.val >= crrMax) {
            maxCount = 1;
            crrMax = root.val;
        }
        int l_count = countGoodNodes(root.left, crrMax);
        int r_count = countGoodNodes(root.right, crrMax);
        return maxCount + l_count + r_count;
    }

}
