package BinarySearchTree;

public class LowestCommonAncestorBST {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
        }
    }

    public static Node lowestCommonAncestor(Node root, Node p, Node q) {

        if (root == null) return null;      // Base case

        // If both targets are smaller: search left subtree
        if (p.data < root.data && q.data < root.data) {
            return lowestCommonAncestor(root.left, p, q);
        }

        // Both targets are greater: search right subtree
        if (p.data > root.data && q.data > root.data) {
            return lowestCommonAncestor(root.right, p, q);
        }

        // Targets are on opposite sides, or one matches root
        return root;
    }

    public static void main(String[] args) {

/*                 6
                /    \
               2       8
              / \     / \
             0   4   7   9
                / \
               3   5

       p = 2, q = 4     LCA = 2  */

        Node root = new Node(6);
        root.left = new Node(2);
        root.right = new Node(8);

        root.left.left = new Node(0);
        root.left.right = new Node(4);

        root.left.right.left = new Node(3);
        root.left.right.right = new Node(5);

        root.right.left = new Node(7);
        root.right.right = new Node(9);

        Node p = root.left;        // Node 2
        Node q = root.left.right;  // Node 4

        Node lca = lowestCommonAncestor(root, p, q);

        System.out.println("LCA: " + lca.data);
    }
}
