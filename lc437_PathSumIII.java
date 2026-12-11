public class lc437_PathSumIII {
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

    public int pathSum(TreeNode root, int targetSum) {
        if(root == null){
            return 0;
        }
        int count = countSum(root, targetSum);
        int left = pathSum(root.left, targetSum);
        int right = pathSum(root.right, targetSum);
        return count + left + right;
    }
    private int countSum(TreeNode root, targetSum){
        if(root == null){
            return 0;
        }
        int leftPath = countSum(root.left, targetSum);
        return leftPath + rightPath + crrCount;
    }
}
