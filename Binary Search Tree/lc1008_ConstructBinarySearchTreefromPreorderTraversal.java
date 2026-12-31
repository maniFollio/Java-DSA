public class lc1008_ConstructBinarySearchTreefromPreorderTraversal {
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

    int i = 0;

    public TreeNode bstFromPreorder(int[] preorder) {
        return helperFun(preorder, Integer.MAX_VALUE);
    }

    TreeNode helperFun(int[] preorder, int bound) {
        if (preorder.length == i || preorder[i] > bound) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[i++]);
        root.left = helperFun(preorder, root.val);
        root.right = helperFun(preorder, bound);
        return root;
    }
}
