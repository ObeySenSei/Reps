package BinarySearchTree;

public class test {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    public static Node helper(int[] preorder, int[] index, int bound) {
        if (index[0] == preorder.length || preorder[index[0]] > bound) {
            return null;
        }
        Node root = new Node(preorder[index[0]]);
        index[0]++;

        root.left = helper(preorder, index, root.data);
        root.right = helper(preorder, index, bound);

        return root;         // return the main node at the end
    }
    public static Node bstFromPreorder (int[] preorder) {
        int[] index = {0};
        return helper(preorder, index, Integer.MAX_VALUE);
    }


    public static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

/*                 8
                 /   \
                5     10
               / \      \
              1   7      12      */

        int[] preorderArray = {8, 5, 1, 7, 10, 12};

        Node root = bstFromPreorder(preorderArray);

        System.out.print("Inorder Traversal: ");
        inorder(root);

    }
}
