package BinaryTrees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InorderTraversal {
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
        List<Integer> res = inorderTraversal(root);
        for(int i : res){
            System.out.print(i+" ");
        }
        System.out.println();
        List<Integer> res1 = new ArrayList<>();
        inorderTraversalRecursive(root,res1);
        for(int i : res1){
            System.out.print(i+" ");
        }
    }
    public static List<Integer> inorderTraversal(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        TreeNode currNode = root;
        List<Integer> inorder = new ArrayList<>();
        while(true){
            if(currNode != null){
                st.push(currNode);
                currNode = currNode.left;
            }else{
                if(st.isEmpty()){
                    break;
                }
                currNode = st.pop();
                inorder.add(currNode.val);
                currNode = currNode.right;
            }
        }
        return inorder;
    }

    public static void inorderTraversalRecursive(TreeNode root,List<Integer> inorder){
        if(root == null){
            return;
        }
        inorderTraversalRecursive(root.left, inorder);
        inorder.add(root.val);
        inorderTraversalRecursive(root.right, inorder);
    }
}
