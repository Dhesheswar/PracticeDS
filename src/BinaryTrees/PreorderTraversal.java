package BinaryTrees;

import java.util.ArrayList;
import java.util.List;

public class PreorderTraversal {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(6);
        root.left.right.right = new TreeNode(7);

        root.right.right.left = new TreeNode(9);
        List<Integer> res = new ArrayList<>();
        preorderTraversalRecursive(root,res);
        for(int i : res){
            System.out.print(i+" ");
        }
    }

    public static void preorderTraversalRecursive(TreeNode root, List<Integer> preorder){
        if(root == null){
            return;
        }
        preorder.add(root.val);
        preorderTraversalRecursive(root.left,preorder);
        preorderTraversalRecursive(root.right,preorder);
    }
}
