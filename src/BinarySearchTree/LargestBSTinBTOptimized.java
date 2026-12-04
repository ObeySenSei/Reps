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
        /** MIN is set to Integer.MAX_VALUE so that valid left Node values (say when a current node has no child, its own value needs to be inserted)
         can replace MAX_VALUE and vice-versa. **/

        Info left = largestBST(root.left);                  // Process left and right subtrees first
        Info right = largestBST(root.right);

        if (root.data > left.max && root.data < right.min) {     // Check whether the current subtree is a BST

            int min = Math.min(root.data, left.min);
            int max = Math.max(root.data, right.max);

            int size = left.size + right.size + 1;

            return new Info(min, max, size);

        } else {
            // Current subtree is not a BST; pass up the largest valid BST size found below
            return new Info(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.size, right.size));
        }
        /**
         We deliberately reverse the min and max values so that the parent node automatically fails the BST condition.
         The invalid subtree forces its parent to fail the BST condition.
         If either child subtree is invalid, the current subtree cannot be a BST.
         Return the largest valid BST size found in either child subtree.
         */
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
/**

 Why do we include root:  int min = Math.min(root.data, left.min);

 Because the current root is also part of the subtree, so we must include its value when calculating the overall minimum and maximum.
 Remember, we're returning information about the entire subtree rooted at the current node, not just its children.

 Example
    30
   /  \
 10   40
 The left subtree returns: left.min = 10; left.max = 10;
 The right subtree returns: right.min = 40; right.max = 40;
 Now we're processing node 30.

 1. Calculate minimum:
 int min = Math.min(root.data, left.min);
 Compare:
 - Root = 30
 - Left minimum = 10
 Result = 10.

 2. Calculate maximum:
 int max = Math.max(root.data, right.max);
 Compare:
 - Root = 30
 - Right maximum = 40
 Result = 40.


 We can also use a boolean variable passed as parameter for better code modularity.
 */