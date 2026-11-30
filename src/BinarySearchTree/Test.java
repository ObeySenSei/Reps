package BinarySearchTree;
import java.util.Stack;

public class Test {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    public static void getPredSucc(Node root, int key) {

        Node current = root;
        Node predecessor = null;
        Node successor = null;

        while (current != null) {
            if (key < current.data) {
                successor = current;   // set the larger root value as a potential IS
                current = current.left;
            } else if (key > current.data) {
                predecessor = current;   // set the smaller root value as a potential IP
                current = current.right; // Move right to find the IS.
            } else {                     // basically key == root
                if (current.left != null) {
                    predecessor = rightMostNodeLeftSubtree(current.left);
                }
                if (current.right != null) {
                    successor = leftMostNodeLeftSubtree(current.right);
                }
                break;
            }
        }
        if (predecessor != null){
            System.out.println(predecessor.data);
        }
        if (successor != null){
            System.out.println(successor.data);
        }

    }
        public static Node rightMostNodeLeftSubtree(Node root) {
            while (root.left != null){
                root = root.right;
            }
            return root;
        }
        public static Node leftMostNodeLeftSubtree(Node root) {
            while (root.right != null){
                root = root.left;
            }
            return root;
        }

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



