package BinarySearchTree;

public class Test {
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
    private static int largestBST(Node root) {
        if (root == null) return 0;

        if(isBST(root,Integer.MIN_VALUE, Integer.MAX_VALUE)){
            return countNodes(root);          // If the entire tree is a BST
        }
        int leftAns = largestBST(root.left);  //Else search in the left and right subtrees
        int rightAns = largestBST(root.right);

        return Math.max(leftAns,rightAns);      // Since we need the max valued BST from either sides
    }

    private static boolean isBST(Node root, int minValue, int maxValue) {
        if(root == null) return true;

        if ( root.data < minValue || root.data > maxValue){
            return false;
        }
        return isBST(root.left, minValue, root.data) && isBST(root.right, root.data, maxValue);
    }

    private static int countNodes(Node root) {
        if(root == null) return 0;

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

}



