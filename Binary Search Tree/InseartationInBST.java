import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class InseartationInBST {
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

    TreeNode insertIntoBST(TreeNode root, int data) {
        if (root == null) {
            root = new TreeNode(data);
            return root;
        }
        if (data > root.val) {
            root.right = insertIntoBST(root.right, data);
        } else {
            root.left = insertIntoBST(root.left, data);
        }
        return root;
    }

    TreeNode inputData(TreeNode root) {
        Scanner sc = new Scanner(System.in);
        int data = sc.nextInt();
        while (data != -1) {
            root = insertIntoBST(root, data);
            data = sc.nextInt();
        }
        return root;
    }

    void levelTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if (root == null) {
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode currNode = q.remove();
                System.out.print(currNode.val + "   ");
                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
                // list.add(currNode.val);
            }
            System.out.println();
        }
        // return list;
    }

    public static void main(String[] args) {
        InseartationInBST tree = new InseartationInBST();
        TreeNode root = null;
        System.out.println("Enter TreeNode Data");
        root = tree.inputData(root);
        System.out.println("Binary Search Tree in Leve Order");
        tree.levelTraversal(root);
    }
}
