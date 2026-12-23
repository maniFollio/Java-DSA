public class lc108_ConvertSortedArraytoBinarySearchTree {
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

    public TreeNode sortedArrayToBST(int[] nums) {
        int start = 0;
        int end = nums.length;
        int mid = (start + end) / 2;
        TreeNode root = null;
        helperFun(nums, start, mid);
        return root;
    }

    TreeNode helperFun(int[] nums, int start, int end) {
        if (start > end) {
            return null;
        }
        int mid = (start + end) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = helperFun(nums, start, mid - 1);
        root.right = helperFun(nums, mid + 1, end);
        return root;
    }

    public static void main(String[] args) {
        int[] nums = { -10, -3, 0, 5, 9 };
        lc108_ConvertSortedArraytoBinarySearchTree tree = new lc108_ConvertSortedArraytoBinarySearchTree();
        tree.sortedArrayToBST(nums);
    }

}
