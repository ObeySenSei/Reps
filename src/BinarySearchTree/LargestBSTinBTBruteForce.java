package BinarySearchTree;

public class LargestBSTinBTBruteForce {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static boolean isBST(Node root, int min, int max) {    ///  Check whether a subtree is a valid BST
        if (root == null) return true;

        if (root.data <= min || root.data >= max) {                // <= No duplicates allowed
            return false;
        }

        return isBST(root.left, min, root.data)          // 60 is the upperbound for left subtrees
                && isBST(root.right, root.data, max);    // 60 is the lowerbound for the right subtrees
    }


    public static int countNodes(Node root) {         ///  countNodes counts all nodes in a subtree without checking whether it is a valid BST.
        if (root == null) return 0;

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    // Find the largest BST
    public static int largestBST(Node root) {

        if (root == null) return 0;

        // Case 1: If the entire subtree is a BST
        if (isBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE)) {
            return countNodes(root);
        }

        // Otherwise, search in left and right subtrees
        int leftAns = largestBST(root.left);
        int rightAns = largestBST(root.right);

        return Math.max(leftAns, rightAns);
    }

    public static void main(String[] args) {

        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(60);

        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right.left = new Node(45);
        root.right.right = new Node(70);

        System.out.println("Largest BST Size: " + largestBST(root));
    }
}
/**

 Base case (root == null): Empty subtrees contribute 0 nodes and stop recursion.

 How It Works & Why It's "Brute Force"
 Top-down check: At every node, it first asks whether the entire subtree rooted there is a BST.
 If yes, it counts all nodes in that subtree and stops going deeper for that branch.
 Fallback recursion: If not, it splits left and right to find the best valid BST inside either child subtree,
 then takes Math.max(leftAns, rightAns).

 Time complexity: O(n²) in the worst case (for example, a skewed tree where isBST is called repeatedly on overlapping subtrees).
 Space complexity is O(h) for the recursion stack, where h is the tree height.

 */