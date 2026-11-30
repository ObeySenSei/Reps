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
            stack.push(root);         // s.push (15)
            root = root.left;              // 15.left = 9   Now Root = 9    Stack  becomes 9,15      9.left == null, While condition finishes.
        }                              // We passed 15 into pushLeft(), so how did 9 get there? Because of this line: root = root.left
    }

    // Return the next smallest element
    public int next() {
        Node ans = stack.peek();
        stack.pop();

        if (ans.right != null) {
            pushLeft(ans.right);         // Push 9 - 7.right i.e 15.        We return to next and then 9 gets printed before 15 (ans.data)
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
/**

 The most important thing to understand : You might be thinking: We passed 15 into pushLeft(), so how did 9 get there?
 Because of this line:   root = root.left       It automatically moves from node 15 to node 9.

 And this line:  s.push(root):  Pushes whichever node root currently points to.
 In simple language: We pass 15 into the method, push 15, move to its left child 9, push 9, and stop when there are no more left children.
 That's how 9 gets onto the Stack without us explicitly writing s.push(9).

 */
