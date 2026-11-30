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
            root = root.left;                // 9.left == null, so stop
        }
    }

    // Return the next smallest element
    public int next() {
        Node ans = stack.peek();
        stack.pop();

        if (ans.right != null) {
            pushLeft(ans.right);         // Push 9 - 7.right i.e 15
        }

        return ans.data;                      // Return 7
    }

    // Check whether more elements exist
    public boolean hasNext() {
        return !stack.isEmpty();                // stack.size() > 0 ;  method runs till there are elements in the Stack
    }

    // Main method
    public static void main(String[] args) {

/*                7
                /   \
               3    15
                  /    \
                 9      20                  */

        Node root = new Node(7);
        root.left = new Node(3);
        root.right = new Node(15);
        root.right.left = new Node(9);
        root.right.right = new Node(20);

        // Create BST Iterator
        BSTIterator iterator = new BSTIterator(root);

        // Print elements in ascending order
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " -> ");
        }
    }
}
