package BinarySearchTree;

public class Test {
    static class Node {
        int data;
        Node right, left ;
        Node(int data){
            this.data = data;
        }
    }
    static class Info{
        int min, max, size;
        Info(int min, int max, int size){
            this.min = min;
            this.max = max;
            this.size = size;
        }
    }

    public static Info largestBST(Node root){
        if(root==null) return new Info (Integer.MAX_VALUE, Integer.MIN_VALUE, 0);

        Info left = largestBST(root.left);
        Info right = largestBST(root.right);

        if(root.data > left.max && root.data < right.min){  // only when my root is valid

            int min = Math.min(root.data, left.min);
            int max = Math.max(root.data, right.max);

            int size = left.size + right.size + 1;

            return new Info(min, max, size);
        }

        else {    /// we return only the size since we already know a node cannot be a valid BST if either of its left/right child is Invalid.
            return new Info (Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.size, right.size));
        }
    }


    public static void main(String[] args) {
        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(60);

        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right.left = new Node(45);
        root.right.right = new Node(70);

        Info ans = largestBST(root);
        System.out.println("Largest BST Size: " + ans.size);
    }
}



