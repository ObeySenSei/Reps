package BinarySearchTree;

public class InorderPredecessorSuccessorBST {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
        }
    }

    // Insert elements into BST
    public static Node insert(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        }
        else {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Find Inorder Predecessor and Successor
    public static void findPreSuc(Node root, int key) {

        Node predecessor = null;
        Node successor = null;

        Node curr = root;

        while (curr != null) {

            if (curr.data == key) {

                // Find predecessor
                if (curr.left != null) {

                    Node temp = curr.left;

                    while (temp.right != null) {
                        temp = temp.right;
                    }

                    predecessor = temp;
                }

                // Find successor
                if (curr.right != null) {

                    Node temp = curr.right;

                    while (temp.left != null) {
                        temp = temp.left;
                    }

                    successor = temp;
                }

                break;
            }

            else if (key < curr.data) {

                successor = curr;
                curr = curr.left;
            }

            else {

                predecessor = curr;
                curr = curr.right;
            }
        }

        // Print results
        if (predecessor != null) {
            System.out.println("Inorder Predecessor: " + predecessor.data);
        }
        else {
            System.out.println("Inorder Predecessor: Does not exist");
        }

        if (successor != null) {
            System.out.println("Inorder Successor: " + successor.data);
        }
        else {
            System.out.println("Inorder Successor: Does not exist");
        }
    }

    // Main method
    public static void main(String[] args) {

        Node root = null;

        // Construct BST
        int[] values = {8, 5, 12, 2, 6, 10, 14};

        for (int value : values) {
            root = insert(root, value);
        }

        // Given key
        int key = 8;

        // Find predecessor and successor
        findPreSuc(root, key);
    }
}
