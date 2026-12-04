package BinarySearchTree;

public class LargestBSTinBTOptimized {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }
    static class Info {            // Stores information about each subtree

        int min;
        int max;
        int size;

        Info(int min, int max, int size) {
            this.min = min;
            this.max = max;
            this.size = size;
        }
    }

    public static Info largestBST(Node root) {

        ///  An empty subtree is also a valid BST
        if (root == null) {
            return new Info(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }
        /* MIN is set to Integer.MAX_VALUE so that valid left Node values (say when a current node has no child, its own value needs to be inserted)
         can replace MAX_VALUE and vice-versa. */

        // Process left and right subtrees first
        Info left = largestBST(root.left);
        Info right = largestBST(root.right);

        // Check whether the current subtree is a BST
        if (root.data > left.max && root.data < right.min) {

            int min = Math.min(root.data, left.min);
            int max = Math.max(root.data, right.max);

            int size = left.size + right.size + 1;

            return new Info(min, max, size);

        } else {
            // Current subtree is not a BST; pass up the largest valid BST size found below
            return new Info(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.size, right.size));
        }
    }

    public static void main(String[] args) {

        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(60);

        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right.left = new Node(45);
        root.right.right = new Node(70);

        Info ans = largestBST(root);

        System.out.println("Largest BST Size: " + ans.size);
    }
}
