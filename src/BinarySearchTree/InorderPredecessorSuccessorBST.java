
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

    public static Node rightMostValueInLeftSubtree(Node root) {    /// Find rightmost node in left subtree (Predecessor) if key == root.
        while (root.right != null) {
            root = root.right;
        }
        return root;
    }

    public static Node leftMostValueInRightSubtree(Node root) {   /// Find leftmost node in right subtree (Successor)    if key == root.
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }


    public static void getPredSucc(Node root, int key) {         ///  Find Inorder Predecessor and Successor

        Node current = root;
        Node predecessor = null;
        Node successor = null;

        while (current != null) {

            if (key < current.data) {       // Case 1: Key is smaller than current node
                successor = current;
                current = current.left;
            }

            else if (key > current.data) {   // Case 2: Key is greater than current node
                predecessor = current;
                current = current.right;
            }

            ///  Case 3: Key is found (key == root), pass the value up to one of the two methods
            else {
                // Find predecessor in left subtree
                if (current.left != null) {
                    predecessor = rightMostValueInLeftSubtree(current.left);
                }

                // Find successor in right subtree      (Both if-statements will be executed - Dryrun in Copy)
                if (current.right != null) {
                    successor = leftMostValueInRightSubtree(current.right);
                }
                break;
            }
        }

        // Print predecessor
        if (predecessor != null) {
            System.out.println("Inorder Predecessor: " + predecessor.data);
        } else {
            System.out.println("Inorder Predecessor: None");
        }

        // Print successor
        if (successor != null) {
            System.out.println("Inorder Successor: " + successor.data);
        } else {
            System.out.println("Inorder Successor: None");
        }
    }

    // Main method
    public static void main(String[] args) {

        Node root = new Node(8);
        root.left = new Node(5);
        root.right = new Node(12);
        root.left.left = new Node(2);
        root.left.right = new Node(6);
        root.right.left = new Node(10);
        root.right.right = new Node(14);

        int key = 8;

        getPredSucc(root, key);
    }
}
