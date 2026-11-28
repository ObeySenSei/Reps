package BinaryTrees;
import java.util.LinkedList;
import java.util.Queue;

public class PopulateNextRightPointer {
    static class Node {
        int val;
        Node left, right, next;

        Node(int val) {
            this.val = val;
        }
    }
    public static Node connect(Node root) {
        if (root == null) return null;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                Node curr = q.poll();

                if (i < size - 1) {             // 0 < 1-1 i.e  (0 < 0)- FALSE. Therefore, we don't assign curr.next        // If i hasn't reached the end Node of the current level.
                    curr.next = q.peek();
                } else {
                    curr.next = null;           // Else we explicitly make the last Node to point to Null
                }
                if (curr.left != null) q.add(curr.left);           // Then we add Nodes 2 and 3 to our Queue.
                if (curr.right != null) q.add(curr.right);
            }
        }
        return root;
 // The queue is now empty, the while loop ends, and connect returns root (1) with every level wired from left-to-right and ending in null.
    }

    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        connect(root);

        Node levelStart = root;
        while (levelStart != null) {

            Node curr = levelStart;

            while (curr != null) {
                System.out.print(curr.val + " -> ");
                curr = curr.next;
            }

            System.out.println("NULL");
            levelStart = levelStart.left;
        }
    }
}
