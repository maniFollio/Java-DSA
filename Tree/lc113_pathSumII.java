import java.util.List;
import java.util.ArrayList;

public class lc113_pathSumII {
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

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currList = new ArrayList<>();
        helperFunction(root, targetSum, currList, result);
        return result;
    }

    private void helperFunction(TreeNode root, int targetSum, List<Integer> currList, List<List<Integer>> result) {
        if (root == null) {
            return;
        }
        currList.add(root.val);
        if (root.left == null && root.right == null && targetSum == root.val) {
            result.add(new ArrayList<>(currList));
        } else {
            helperFunction(root.left, targetSum - root.val, currList, result);
            helperFunction(root.right, targetSum - root.val, currList, result);
        }
        currList.remove(currList.size() - 1);
    }
}