package BinarySearchTree;
import java.util.Stack;

public class BSTIterator {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
        }
    }

    Stack<Node> stack = new Stack<>();      // Stack to maintain the inorder traversal (ascending order)

    // Constructor
    public BSTIterator(Node root) {
        pushLeft(root);
    }

    // Push all leftmost nodes into the Stack
    private void pushLeft(Node root) {
        while (root != null) {
            stack.push(root);
            root = root.left;
        }
    }

    // Return the next smallest element
    public int next() {

        Node curr = stack.pop();

        if (curr.right != null) {
            pushLeft(curr.right);
        }

        return curr.data;
    }

    // Check whether more elements exist
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    // Main method
    public static void main(String[] args) {

        // Construct BST
        Node root = new Node(7);
        root.left = new Node(3);
        root.right = new Node(15);
        root.right.left = new Node(9);
        root.right.right = new Node(20);

        // Create BST Iterator
        BSTIterator iterator = new BSTIterator(root);

        // Print elements in ascending order
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
