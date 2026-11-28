package BinarySearchTree;
import java.util.*;

public class ConstructBSTPreorderBruteForce {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node constructBST(int[] preorder) {
        if (preorder.length == 0) {
            return null;
        }

        Node root = new Node(preorder[0]);        // Set the first element as the root

        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();

        /// Separate smaller and greater elements
        for (int i = 1; i < preorder.length; i++) {

            if (preorder[i] < root.data) {
                left.add(preorder[i]);
            } else {
                right.add(preorder[i]);
            }
        }

        // Convert left ArrayList into int[]
        int[] leftArray = new int[left.size()];
        for (int i = 0; i < left.size(); i++) {
            leftArray[i] = left.get(i);
        }

        int[] rightArray = right.stream().mapToInt(Integer::intValue).toArray();

        root.left = constructBST(leftArray);     /// Recursively construct left and right subtrees
        root.right = constructBST(rightArray);

        return root;
    }
    public static void inorder(Node root) {   // Inorder Traversal
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    public static void preorder(Node root) {   // Preorder Traversal
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {

//                  8
//                /   \
//               5     10
//              / \      \
//             1   7      12

        int[] preorderArray = {8, 5, 1, 7, 10, 12};
        Node root = constructBST(preorderArray);

        System.out.print("Inorder Traversal: ");
        inorder(root);
        System.out.println();

        System.out.print("Preorder Traversal: ");
        preorder(root);

    }
}
