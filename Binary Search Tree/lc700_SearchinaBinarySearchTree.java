
public class lc700_SearchinaBinarySearchTree {
    class TreeNode {
        int val;
        TreeNode right;
        TreeNode left;

        TreeNode(int data) {
            this.val = data;
            right = null;
            left = null;
        }
    }

    // class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null) {
            return root;
        }
        if (root.val == val) {
            return root;
        }
        if (val > root.val) {
            return searchBST(root.right, val);
        } else {
            return searchBST(root.left, val);
        }
    }
}
//700. Search in a Binary Search Tree
// Correct But Solved Like the Binary Tree Approach.
// class Solution {
// public TreeNode searchBST(TreeNode root, int val) {
// if (root == null) {
// return root;
// }
// if (root.val == val) {
// return root;
// }

// TreeNode left = searchBST(root.left, val);
// TreeNode right = searchBST(root.right, val);

// return (left != null) ? left : right;
// }
// }
