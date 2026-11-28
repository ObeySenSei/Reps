package BinarySearchTree;

public class test {
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    public static Node helper (int[] preOrder, int[] index, int upperbound){
        if(index[0] >= preOrder.length|| preOrder[index[0]] > upperbound){
            return null;
        }
        Node root = new Node(preOrder[index[0]]);
        index[0]++;

        root.left = helper(preOrder, index, root.data);
        root.right = helper(preOrder, index, upperbound);

        return root;
    }
    public static Node bstFromPreorder(int[] preorder) {
        int[] index = {0};
        return helper(preorder,index,Integer.MAX_VALUE);
    }
    public static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

/*                 8
                 /   \
                5     10
               / \      \
              1   7      12      */

        int[] preorderArray = {8, 5, 1, 7, 10, 12};

        Node root = bstFromPreorder(preorderArray);

        System.out.print("Inorder Traversal: ");
        inorder(root);

    }
}
